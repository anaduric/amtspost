package com.example.amtspost.data.local.model.dao

import com.example.amtspost.data.local.model.schema.Analyses
import com.example.amtspost.data.local.model.schema.Letters
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

class Letter(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Letter>(Letters)
    var title by Letters.title
    var date by Letters.date
    var userId by Letters.userId

    val analysis by Analysis backReferencedOn Analyses.letterId
}