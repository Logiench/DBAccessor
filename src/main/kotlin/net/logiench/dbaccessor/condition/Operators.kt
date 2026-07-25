package net.logiench.dbaccessor.condition

import net.logiench.dbaccessor.column.ColumnDef

infix fun <T : Any> ColumnDef<T>.eq(value: T) =
    SimpleCondition("$name = ?", listOf(value))

infix fun <T : Any> ColumnDef<T>.gt(value: T) =
    SimpleCondition("$name > ?", listOf(value))

infix fun <T : Any> ColumnDef<T>.lt(value: T) =
    SimpleCondition("$name < ?", listOf(value))