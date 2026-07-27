package com.example.amtspost.data.local.model.schema

import org.jetbrains.exposed.v1.core.ReferenceOption
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.datetime.CurrentDateTime
import org.jetbrains.exposed.v1.datetime.datetime

object Analyses : IntIdTable("analysis") {
    val explanation = text("explanation")
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)
    val letterId = reference("letter_id", Letters, onDelete = ReferenceOption.CASCADE)
}