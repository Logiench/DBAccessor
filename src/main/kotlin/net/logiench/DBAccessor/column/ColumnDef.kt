package net.logiench.logienchProxy.database.column

import java.sql.ResultSet
import kotlin.reflect.KClass

data class ColumnDef<T : Any>(
    val name: String,
    val sqlType: SqlType,
    val kClass: KClass<T>?,
    val mapper: (ResultSet, String) -> T?,

    val primaryKey: Boolean = false,
    val nullable: Boolean = true,
    val unique: Boolean = false,
    val defaultValue: Any? = null,
    val defaultExpression: String? = null,
    val autoIncrement: Boolean = false
)