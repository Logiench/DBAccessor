package net.logiench.logienchProxy.database.condition

import net.logiench.logienchProxy.database.column.ColumnDef

infix fun <T : Any> ColumnDef<T>.eq(value: T) =
    SimpleCondition("$name = ?", listOf(value))

infix fun <T : Any> ColumnDef<T>.gt(value: T) =
    SimpleCondition("$name > ?", listOf(value))

infix fun <T : Any> ColumnDef<T>.lt(value: T) =
    SimpleCondition("$name < ?", listOf(value))