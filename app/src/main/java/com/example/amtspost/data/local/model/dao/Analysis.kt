package com.example.amtspost.data.local.model.dao

import com.example.amtspost.data.local.model.schema.Analyses
import com.example.amtspost.data.local.model.schema.Deadlines
import com.example.amtspost.data.local.model.schema.Todos
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

class Analysis(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Analysis>(Analyses)

    var explanation by Analyses.explanation
    var createdAt by Analyses.createdAt

    var letter by Letter referencedOn Analyses.letterId

    val deadlines by Deadline referrersOn Deadlines.analysisId
    val todos by Todo referrersOn Todos.analysisId
}