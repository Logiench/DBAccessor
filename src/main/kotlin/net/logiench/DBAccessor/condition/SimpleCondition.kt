package net.logiench.logienchProxy.database.condition

data class SimpleCondition(
    private val sql: String,
    override val params: List<Any>
) : Condition {

    override fun toSQL(): String = sql
}