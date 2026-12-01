package com.tonikadevi.avatartellekynezix.telemetry

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 * Author: Tonika Devi Avanigadda
 * Common interface for telemetry data sources.
 */

interface TelemetrySource {
    suspend fun getTelemetry(): TelemetryData
}