package net.logiench.dbaccessor.builder

import net.logiench.dbaccessor.condition.Condition
import net.logiench.logienchlib.api.database.LDatabase

class DeleteBuilder(
    private val db: LDatabase,
    private val table: String
) {

    private var condition: Condition? = null

    fun where(condition: Condition): DeleteBuilder {
        this.condition = condition
        return this
    }

    fun execute(): Int {
        val sql = buildString {
            append("DELETE FROM $table")
            condition?.let {
                append(" WHERE ")
                append(it.toSQL())
            }
        }

        return db.execute(sql, *(condition?.params?.toTypedArray() ?: emptyArray()))
    }
}