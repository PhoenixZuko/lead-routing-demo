package com.energiejungle.leadrouting.models

data class LeadRequest(
    val homeType: String,
    val surface: Int,
    val insulation: String,
    val budget: Int,
    val occupants: Int
)
