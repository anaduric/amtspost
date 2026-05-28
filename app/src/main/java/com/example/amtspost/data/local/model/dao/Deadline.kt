package com.example.amtspost.data.local.model.dao

import com.example.amtspost.data.local.model.schema.Deadlines
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

class Deadline(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Deadline>(Deadlines)

    var title by Deadlines.content
    var dueDate by Deadlines.dueDate

    var analysis by Analysis referencedOn Deadlines.analysisId
}