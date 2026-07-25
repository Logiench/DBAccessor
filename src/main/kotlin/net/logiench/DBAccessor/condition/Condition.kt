package net.logiench.logienchProxy.database.condition

interface Condition {
    fun toSQL(): String
    val params: List<Any>
}