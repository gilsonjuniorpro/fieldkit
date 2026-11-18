package com.fieldkit.data.local

import androidx.room.TypeConverter
import com.fieldkit.domain.model.ChecklistItemType
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import org.json.JSONArray
import org.json.JSONObject

class Converters {
    @TypeConverter
    fun fromInspectionType(type: InspectionType): String = type.name

    @TypeConverter
    fun toInspectionType(value: String): InspectionType = try {
        InspectionType.valueOf(value)
    } catch (e: Exception) {
        InspectionType.ENTRADA
    }

    @TypeConverter
    fun fromInspectionStatus(status: InspectionStatus): String = status.name

    @TypeConverter
    fun toInspectionStatus(value: String): InspectionStatus = try {
        InspectionStatus.valueOf(value)
    } catch (e: Exception) {
        InspectionStatus.PENDENTE
    }

    @TypeConverter
    fun fromChecklistItemType(type: ChecklistItemType): String = type.name

    @TypeConverter
    fun toChecklistItemType(value: String): ChecklistItemType = try {
        ChecklistItemType.valueOf(value)
    } catch (e: Exception) {
        ChecklistItemType.TEXTO
    }

    @TypeConverter
    fun fromInspectionRoomList(rooms: List<InspectionRoom>): String {
        val jsonArray = JSONArray()
        rooms.forEach { room ->
            val jsonObject = JSONObject().apply {
                put("id", room.id)
                put("name", room.name)
                put("totalItems", room.totalItems)
                put("completedItems", room.completedItems)
                put("hasIssues", room.hasIssues)
            }
            jsonArray.put(jsonObject)
        }
        return jsonArray.toString()
    }

    @TypeConverter
    fun toInspectionRoomList(value: String): List<InspectionRoom> {
        if (value.isBlank()) return emptyList()
        val rooms = mutableListOf<InspectionRoom>()
        try {
            val jsonArray = JSONArray(value)
            for (i in 0 until jsonArray.length()) {
                val jsonObject = jsonArray.getJSONObject(i)
                rooms.add(
                    InspectionRoom(
                        id = jsonObject.optString("id", ""),
                        name = jsonObject.optString("name", ""),
                        totalItems = jsonObject.optInt("totalItems", 0),
                        completedItems = jsonObject.optInt("completedItems", 0),
                        hasIssues = jsonObject.optBoolean("hasIssues", false)
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return rooms
    }
}
