package com.example.shalatku.navigation

import kotlinx.serialization.Serializable

// Top-level destinations (shown in the Navigation Bar)
@Serializable
object Home

@Serializable
object Tracker

@Serializable
object Tasbih

// "Log" would collide with android.util.Log only if that class were imported.
// This project never imports android.util.Log, so the route keeps the name Log.
@Serializable
object Log

// Secondary destination: only reachable from Tracker, no Navigation Bar.
@Serializable
data class PrayerDetail(val name: String)
