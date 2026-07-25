package net.logiench.dbaccessor.condition

interface Condition {
    fun toSQL(): String
    val params: List<Any>
}