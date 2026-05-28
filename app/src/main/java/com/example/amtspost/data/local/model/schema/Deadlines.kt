package com.example.amtspost.data.local.model.schema

import org.jetbrains.exposed.v1.core.ReferenceOption
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.datetime.datetime

object Deadlines : IntIdTable("deadlines") {
    val analysisId = reference("analysis_id", Analyses, onDelete = ReferenceOption.CASCADE)
    val content = text("content")
    val dueDate = datetime("due_date")
}