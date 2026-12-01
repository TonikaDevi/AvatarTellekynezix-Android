
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: 3D Avatar motion synchronization
 */

package com.tonikadevi.avatartellekynezix

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.tonikadevi.avatartellekynezix.motion.MotionCommand
import io.github.sceneview.Scene
import io.github.sceneview.node.ModelNode
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelLoader
import io.github.sceneview.math.Position
import io.github.sceneview.math.Rotation

@Composable
fun Avatar3DViewer(
    resetKey: Int = 0,
    motionCommand: MotionCommand = MotionCommand()
) {

    key(resetKey) {

        val engine = rememberEngine()

        val modelLoader = rememberModelLoader(engine)

        val modelNode = remember(modelLoader) {

            ModelNode(
                modelInstance =
                    modelLoader.createModelInstance(
                        "models/CesiumMan.glb"
                    ),
                scaleToUnits = 0.38f,
                centerOrigin = Position(
                    x = 0.0f,
                    y = -0.3f,
                    z = 0.0f
                )
            )
        }

        val initialPosition = remember(modelNode) {
            modelNode.position
        }

        // Apply the latest accepted motion command.
        LaunchedEffect(modelNode, motionCommand) {

            val pitch =
                motionCommand.pitch.coerceIn(-1f, 1f)

            val yaw =
                motionCommand.yaw.coerceIn(-1f, 1f)

            val roll =
                motionCommand.roll.coerceIn(-1f, 1f)

            val actuator =
                motionCommand.actuator.coerceIn(-1f, 1f)

            modelNode.rotation = Rotation(
                x = pitch * 45f,
                y = yaw * 90f,
                z = roll * 45f
            )

            // Simulated secondary actuator:
            // vertical movement of the Avatar.
            modelNode.position = Position(
                x = initialPosition.x,
                y = initialPosition.y + actuator * 0.15f,
                z = initialPosition.z
            )
        }

        Scene(
            modifier = Modifier.fillMaxSize(),
            engine = engine,
            modelLoader = modelLoader,
            childNodes = listOf(modelNode)
        )
    }
}
