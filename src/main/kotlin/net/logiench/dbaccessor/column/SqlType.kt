package net.logiench.dbaccessor.column

enum class SqlType(val sql: String) {
    UUID("UUID"),
    CHAR("VARCHAR(16)"),
    IP("VARCHAR(45)"),
    STRING("VARCHAR(255)"),
    BYTE("TINYINT"),
    INT("INT"),
    BIGINT("BIGINT"),
    BOOLEAN("TINYINT(1)"),
    TIMESTAMP("TIMESTAMP")
}