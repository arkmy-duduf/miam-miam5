package com.example.miammiam5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items")
data class ItemEntity(
  @PrimaryKey(autogenerate = true) val id: Long = 0,
  val name: String,
  val unit: String,
  val quantity: Double,
  val location: String
)
