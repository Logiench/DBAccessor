package net.logiench.dbaccessor.builder.query

import net.logiench.dbaccessor.column.ColumnDef
import java.sql.ResultSet

fun <T : Any> ResultSet.get(column: ColumnDef<T>): T? {
    return column.mapper(this, column.name)
}