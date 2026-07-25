package net.logiench.logienchProxy.database.builder

import net.logiench.logienchProxy.database.column.ColumnDef
import net.logiench.logienchlib.api.database.LDatabase

class InsertBuilder(
    private val db: LDatabase,
    private val table: String
) {

    private val cols = mutableListOf<ColumnDef<*>>()
    private val values = mutableListOf<Any>()

    fun <T : Any> set(col: ColumnDef<T>, value: T): InsertBuilder {
        cols += col
        values += value
        return this
    }

    fun execute(): Int {
        val sql = "INSERT INTO $table (${cols.joinToString { it.name }}) VALUES (${
            cols.joinToString { "?" }
        })"

        return db.execute(sql, *values.toTypedArray())
    }
}