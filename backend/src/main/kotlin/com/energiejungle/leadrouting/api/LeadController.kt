package com.energiejungle.leadrouting.api

import com.energiejungle.leadrouting.models.LeadRequest
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/lead")
class LeadController {

    @PostMapping("/route")
    fun routeLead(@RequestBody lead: LeadRequest): Map<String, Any?> {

        val recommendation = when {
            lead.insulation == "poor" -> "Hybrid Heat Pump"
            lead.surface > 140 -> "Full Electric Heat Pump (large capacity)"
            lead.budget < 12000 -> "Hybrid Heat Pump"
            else -> "Full Electric Heat Pump"
        }

        val partnerName = when (recommendation) {
            "Hybrid Heat Pump" -> "HybridWarmte BV"
            else -> "EcoHeat Solutions"
        }

        val partnerUrl = when (recommendation) {
            "Hybrid Heat Pump" -> "https://hybridwarmte.nl/integrations/leads"
            else -> "https://ecoheat.nl/api/leads"
        }

        val score = when (recommendation) {
            "Hybrid Heat Pump" -> 72
            else -> 88
        }

        return mapOf(
            "recommendation" to recommendation,
            "score" to score,
            "partnerName" to partnerName,
            "partnerUrl" to partnerUrl,
            "input" to lead
        )
    }
}
