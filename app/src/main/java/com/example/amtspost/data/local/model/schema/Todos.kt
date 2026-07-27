package com.example.amtspost.data.local.model.schema

import org.jetbrains.exposed.v1.core.ReferenceOption
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable

object Todos : IntIdTable("todos") {
    val analysisId = reference("analysis_id", Analyses, onDelete = ReferenceOption.CASCADE)
    val task =  text("task")
    val isCompleted = bool("is_completed").default(false)
}