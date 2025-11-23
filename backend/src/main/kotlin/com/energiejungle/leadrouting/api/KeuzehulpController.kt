package com.energiejungle.leadrouting.api

import org.springframework.core.io.ClassPathResource
import org.springframework.web.bind.annotation.*
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.core.type.TypeReference
import java.io.File
import java.time.LocalDateTime
import java.util.concurrent.atomic.AtomicInteger
import java.util.UUID

@RestController
@RequestMapping("/api/keuzehulp")
class KeuzehulpController {

    private val mapper = ObjectMapper()
    private val idCounter = AtomicInteger(1)

    // ---------- GET QUESTIONS ----------
    @GetMapping("/questions")
    fun getQuestions(): Map<String, Any> {
        val resource = ClassPathResource("keuzehulp.json")
        val questions: Map<String, Any> = mapper.readValue(
            resource.inputStream,
            object : TypeReference<Map<String, Any>>() {}
        )
        return mapOf("questions" to questions["questions"]!!)
    }

    // ---------- SCORE CALC ----------
    private fun calculateScore(
        answers: Map<String, String>,
        questions: List<Map<String, Any>>
    ): Int {
        var total = 0

        for (q in questions) {
            val id = q["id"] as String
            val answer = answers[id] ?: continue

            when (q["type"]) {
                "select" -> {
                    val options = q["options"] as List<Map<String, Any>>
                    val opt = options.firstOrNull { it["value"] == answer }
                    if (opt != null) total += opt["score"] as Int
                }

                "number" -> {
                    val cfg = q["scoreRange"] as Map<String, Any>
                    val factor = (cfg["factor"] as Number).toDouble()
                    val numericValue = answer.toDoubleOrNull() ?: 0.0
                    total += (numericValue * factor).toInt()
                }
            }
        }

        return total
    }


    // ---------- SUBMIT ANSWERS ----------
    @PostMapping("/submit")
    fun submit(@RequestBody answers: Map<String, String>): Map<String, Any?> {

        val resource = ClassPathResource("keuzehulp.json")

        val parsed: Map<String, Any> = mapper.readValue(
            resource.inputStream,
            object : TypeReference<Map<String, Any>>() {}
        )

        @Suppress("UNCHECKED_CAST")
        val questions = parsed["questions"] as List<Map<String, Any>>

        @Suppress("UNCHECKED_CAST")
        val partners = parsed["partners"] as List<Map<String, Any>>

        val score = calculateScore(answers, questions)

        val recommendation =
            when {
                score >= 70 -> "Full Electric Heat Pump"
                score >= 40 -> "Hybrid Heat Pump"
                else -> "Consult Required"
            }

        val partner = partners.firstOrNull {
            val eligibility = it["eligibility"] as Map<String, Any>
            val accepted = eligibility["acceptedRecommendations"] as List<String>
            accepted.contains(recommendation)
        }

        val partnerUrl = partner?.let {
            val delivery = it["delivery"] as Map<String, Any>
            delivery["endpoint"] ?: delivery["email"]
        }

        val entry = mapOf(
            "id" to UUID.randomUUID().toString(),
            "timestamp" to LocalDateTime.now().toString(),
            "answers" to answers,
            "score" to score,
            "recommendation" to recommendation,
            "partnerName" to partner?.get("name"),
            "partnerUrl" to partnerUrl
        )

        saveLead(entry)

        return entry
    }

    // ---------- SAVE HISTORY ----------
    private fun saveLead(entry: Map<String, Any?>) {
        val file = File("src/main/resources/leads-history.json")

        if (!file.exists()) {
            file.writeText("""{ "history": [] }""")
        }

        val json: MutableMap<String, Any> = mapper.readValue(
            file,
            object : TypeReference<MutableMap<String, Any>>() {}
        )

        val list = (json["history"] as List<Map<String, Any?>>).toMutableList()
        list.add(entry)

        json["history"] = list

        mapper.writerWithDefaultPrettyPrinter().writeValue(file, json)
    }

    // ---------- GET HISTORY ----------
    @GetMapping("/history")
    fun history(): Map<String, Any> {
        val file = File("src/main/resources/leads-history.json")

        if (!file.exists()) {
            return mapOf("history" to emptyList<Map<String, Any>>())
        }

        return mapper.readValue(
            file,
            object : TypeReference<Map<String, Any>>() {}
        )
    }
}
