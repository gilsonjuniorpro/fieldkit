package com.fieldkit.util

import com.fieldkit.domain.model.InspectionSection
import org.json.JSONArray
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TemplateImporter @Inject constructor() {

    fun parseTemplateSections(jsonString: String): List<InspectionSection> {
        val list = mutableListOf<InspectionSection>()
        val array = JSONArray(jsonString)

        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            list.add(
                InspectionSection(
                    id = obj.getString("id"),
                    inspectionId = obj.optString("inspectionId", ""),
                    name = obj.getString("name"),
                    order = obj.optInt("order", i)
                )
            )
        }
        return list
    }
}
