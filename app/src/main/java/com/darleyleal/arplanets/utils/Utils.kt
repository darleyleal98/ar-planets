package com.darleyleal.arplanets.utils

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.Color
import com.google.android.filament.Engine
import com.google.ar.core.Anchor
import io.github.sceneview.ar.node.AnchorNode
import io.github.sceneview.loaders.MaterialLoader
import io.github.sceneview.loaders.ModelLoader
import io.github.sceneview.model.ModelInstance
import io.github.sceneview.node.CubeNode
import io.github.sceneview.node.ModelNode

object Utils {

    private val planets = mapOf(
        "Mercury" to "mercury.glb",
        "Venus" to "venus.glb",
        "Earth" to "earth.glb",
        "Mars" to "mars.glb",
        "Jupiter" to "jupiter.glb",
        "Saturn" to "saturn.glb",
        "Uranus" to "uranus.glb",
        "Neptune" to "neptune.glb"
    )

    fun getModelForPlanets(planet: String): String {
        val modelName = planets[planet] ?: error("Planet $planet not found")
        return "models/$modelName"
    }

    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    fun createAnchorNode(
        engine: Engine,
        materialLoader: MaterialLoader,
        modelLoader: ModelLoader,
        modelInstance: MutableList<ModelInstance>,
        anchor: Anchor,
        model: String
    ): AnchorNode {
        val anchorNode = AnchorNode(engine = engine, anchor = anchor)
        val modelNode = ModelNode(
            modelInstance = modelInstance.apply {
                if (isEmpty()) {
                    this += modelLoader.createInstancedModel(model, 10)
                }
            }.removeLast(),
            scaleToUnits = 0.2f
        ).apply {
            isEditable = true
        }
        val boundingBox = CubeNode(
            engine = engine,
            size = modelNode.extents,
            center = modelNode.center,
            materialInstance = materialLoader.createColorInstance(Color.White)
        ).apply {
            isVisible = false
        }
        modelNode.addChildNode(boundingBox)
        anchorNode.addChildNode(modelNode)
        listOf(modelNode, anchorNode).forEach {
            it.onEditingChanged = { editingTransforms ->
                boundingBox.isVisible = editingTransforms.isNotEmpty()
            }
        }
        return anchorNode
    }

    fun randomModel(): Pair<String, String> {
        val randomIndex = (0 until planets.size).random()
        val planet = planets.keys.elementAt(randomIndex)
        return Pair(planet, getModelForPlanets(planet))
    }
}