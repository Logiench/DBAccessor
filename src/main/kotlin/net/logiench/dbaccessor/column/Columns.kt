package net.logiench.dbaccessor.column

import java.sql.Timestamp
import java.util.*

object Columns {

    fun uuid(name: String) = ColumnDef(
        name,
        SqlType.UUID,
        UUID::class,
        { rs, c -> UUID.fromString(rs.getString(c)) }
    )

    fun chars(name: String) = ColumnDef(
        name,
        SqlType.CHAR,
        String::class,
        { rs, c -> rs.getString(c) }
    )

    fun ip(name: String) = ColumnDef(
        name,
        SqlType.IP,
        String::class,
        { rs, c -> rs.getString(c) }
    )

    fun string(name: String) = ColumnDef(
        name,
        SqlType.STRING,
        String::class,
        { rs, c -> rs.getString(c) }
    )

    fun byte(name: String) = ColumnDef(
        name,
        SqlType.BYTE,
        Byte::class,
        { rs, c -> rs.getByte(c) }
    )

    fun int(name: String) = ColumnDef(
        name,
        SqlType.INT,
        Int::class,
        { rs, c -> rs.getInt(c) }
    )

    fun long(name: String) = ColumnDef(
        name,
        SqlType.BIGINT,
        Long::class,
        { rs, c -> rs.getLong(c) }
    )

    fun boolean(name: String) = ColumnDef(
        name,
        SqlType.BOOLEAN,
        Boolean::class,
        { rs, c -> rs.getBoolean(c) }
    )

    fun timestamp(name: String) = ColumnDef(
        name,
        SqlType.TIMESTAMP,
        Timestamp::class,
        { rs, c -> rs.getTimestamp(c) }
    )
}