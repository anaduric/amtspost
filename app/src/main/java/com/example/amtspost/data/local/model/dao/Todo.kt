package com.example.amtspost.data.local.model.dao

import com.example.amtspost.data.local.model.schema.Todos
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

class Todo(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Todo>(Todos)

    var task by Todos.task
    var isCompleted by Todos.isCompleted

    var analysis by Analysis referencedOn Todos.analysisId
}