package net.logiench.dbaccessor.builder

import net.logiench.dbaccessor.column.ColumnDef
import net.logiench.dbaccessor.condition.Condition
import net.logiench.dbaccessor.builder.query.get
import net.logiench.logienchlib.api.database.LDatabase
import java.sql.ResultSet

class SelectBuilder(
    private val db: LDatabase,
    private val columns: List<ColumnDef<*>>
) {

    private lateinit var table: String
    private var condition: Condition? = null

    fun from(table: String): SelectBuilder {
        this.table = table
        return this
    }

    fun where(condition: Condition): SelectBuilder {
        this.condition = condition
        return this
    }

    fun sql(): String {
        check(::table.isInitialized) { "Table has not been specified. Call from(...)." }

        val cols = columns.joinToString(", ") { "`${it.name}`" }

        return buildString {
            append("SELECT $cols FROM `$table`")

            condition?.let {
                append(" WHERE ")
                append(it.toSQL())
            }
        }
    }

    fun <T> list(mapper: (ResultSet) -> T): List<T> {
        return db.queryList(
            sql(),
            mapper,
            *(condition?.params?.toTypedArray() ?: emptyArray())
        )
    }

    @Suppress("UNCHECKED_CAST")
    fun <T : Any> firstOrNull(): T? {
        require(columns.size == 1) {
            "firstOrNull() は1個取得時のみ利用可能"
        }

        val column = columns.first() as ColumnDef<T>

        return db.queryOne(
            sql(),
            { rs -> rs.get(column) },
            *(condition?.params?.toTypedArray() ?: emptyArray())
        )
    }

    fun <T : Any> first(): T =
        firstOrNull<T>()
            ?: throw NoSuchElementException("存在しません")
}