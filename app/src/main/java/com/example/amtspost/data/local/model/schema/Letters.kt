package com.example.amtspost.data.local.model.schema

import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.datetime.CurrentDateTime
import org.jetbrains.exposed.v1.datetime.datetime

object Letters : IntIdTable("letters") {
    val title = varchar("title", 1000)
    val date = datetime("date").defaultExpression(CurrentDateTime)
    val userId = integer("user_id")
}