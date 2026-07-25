package net.logiench.logienchProxy.database.builder

import net.logiench.logienchProxy.database.column.ColumnDef
import net.logiench.logienchProxy.database.condition.Condition
import net.logiench.logienchlib.api.database.LDatabase

class UpdateBuilder(
    private val db: LDatabase,
    private val table: String
) {

    private val sets = mutableListOf<Pair<ColumnDef<*>, Any>>()
    private var condition: Condition? = null

    fun <T : Any> set(col: ColumnDef<T>, value: T): UpdateBuilder {
        sets += col to value
        return this
    }

    fun where(condition: Condition): UpdateBuilder {
        this.condition = condition
        return this
    }

    fun execute(): Int {
        val params = mutableListOf<Any>()
        params.addAll(sets.map { it.second })
        params.addAll(condition?.params ?: emptyList())

        val setSql = sets.joinToString(", ") { "${it.first.name} = ?" }

        val sql = buildString {
            append("UPDATE $table SET $setSql")
            condition?.let {
                append(" WHERE ")
                append(it.toSQL())
            }
        }

        return db.execute(sql, *params.toTypedArray())
    }
}