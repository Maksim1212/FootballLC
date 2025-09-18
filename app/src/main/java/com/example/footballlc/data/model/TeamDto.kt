package com.example.footballlc.data.model

import com.google.gson.annotations.SerializedName

data class TeamDto(
    @SerializedName("team_key") val teamKey: String,
    @SerializedName("team_name") val teamName: String,
    @SerializedName("team_badge") val teamBadge: String?
)
