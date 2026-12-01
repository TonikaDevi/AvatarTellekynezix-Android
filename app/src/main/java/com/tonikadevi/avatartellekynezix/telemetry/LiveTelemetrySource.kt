package com.tonikadevi.avatartellekynezix.telemetry

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 * Author: Tonika Devi Avanigadda
 *
 * Retrieves telemetry from the local Python
 * test backend using HTTP and JSON.
 */

class LiveTelemetrySource(
    private val endpoint: String =
        "http://127.0.0.1:8000/telemetry"
) : TelemetrySource {

    override suspend fun getTelemetry(): TelemetryData =
        withContext(Dispatchers.IO) {

            var connection: HttpURLConnection? = null

            try {

                connection = URL(endpoint)
                    .openConnection() as HttpURLConnection

                connection.requestMethod = "GET"
                connection.connectTimeout = 3000
                connection.readTimeout = 3000

                connection.setRequestProperty(
                    "Accept",
                    "application/json"
                )

                if (connection.responseCode != 200) {
                    throw Exception(
                        "HTTP error: ${connection.responseCode}"
                    )
                }

                val response = connection.inputStream
                    .bufferedReader()
                    .use { it.readText() }

                val json = JSONObject(response)

                TelemetryData(
                    connectionStatus = ConnectionStatus.valueOf(
                        json.getString("connectionStatus")
                    ),
                    latencyMs = json.getDouble("latencyMs"),
                    throughputKbps = json.getDouble("throughputKbps"),
                    packetLossPercent = json.getDouble(
                        "packetLossPercent"
                    ),
                    rssiDbm = json.getInt("rssiDbm"),
                    snrDb = json.getDouble("snrDb"),
                    avatarStatus = AvatarStatus.valueOf(
                        json.getString("avatarStatus")
                    ),
                    warningMessage = json.getString(
                        "warningMessage"
                    ),
                    timestamp = json.getLong("timestamp")
                )

            } catch (e: CancellationException) {

                throw e

            } catch (e: java.net.ConnectException) {

                TelemetryData(
                    connectionStatus = ConnectionStatus.DISCONNECTED,
                    avatarStatus = AvatarStatus.IDLE,
                    warningMessage = "Telemetry server is offline"
                )

            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e

            } catch (e: Exception) {

                android.util.Log.e(
                    "LiveTelemetrySource",
                    "Telemetry communication failed",
                    e
                )

                TelemetryData(
                    connectionStatus = ConnectionStatus.ERROR,
                    avatarStatus = AvatarStatus.ERROR,
                    warningMessage = "Backend unavailable. Retrying connection..."
                )

            } finally {

                connection?.disconnect()

            }
        }
}