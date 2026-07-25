package net.logiench.logienchProxy.database.column

fun <T : Any> ColumnDef<T>.primaryKey() =
    copy(primaryKey = true)

fun <T : Any> ColumnDef<T>.notNull() =
    copy(nullable = false)

fun <T : Any> ColumnDef<T>.nullable() =
    copy(nullable = true)

fun <T : Any> ColumnDef<T>.unique() =
    copy(unique = true)

fun <T : Any> ColumnDef<T>.default(value: Any) =
    copy(defaultValue = value)

fun <T : Any> ColumnDef<T>.defaultExpression(expression: String) =
    copy(defaultExpression = expression)

fun <T : Any> ColumnDef<T>.autoIncrement() =
    copy(autoIncrement = true)



fun ColumnDef<*>.toSQL(): String = buildString {
    append("`$name` ${sqlType.sql}")

    if (!nullable) append(" NOT NULL")
    if (autoIncrement) append(" AUTO_INCREMENT")
    if (unique) append(" UNIQUE")
    if (primaryKey) append(" PRIMARY KEY")

    defaultExpression?.let {
        append(" DEFAULT $it")
    }

    defaultValue?.let {
        append(" DEFAULT ")
        when (it) {
            is String -> append("'$it'")
            is Boolean -> append(if (it) 1 else 0)
            else -> append(it)
        }
    }
}