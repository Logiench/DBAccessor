package net.logiench.logienchProxy.database.query

import net.logiench.logienchProxy.database.column.ColumnDef
import java.sql.ResultSet

fun <T : Any> ResultSet.get(column: ColumnDef<T>): T? {
    return column.mapper(this, column.name)
}