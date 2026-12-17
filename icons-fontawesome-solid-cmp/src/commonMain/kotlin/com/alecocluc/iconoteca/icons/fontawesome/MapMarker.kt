package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MapMarker: ImageVector
    get() {
        if (_MapMarker != null) {
            return _MapMarker!!
        }
        _MapMarker = ImageVector.Builder(
            name = "MapMarker",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 0f)
                curveTo(86f, 0f, 0f, 84.4f, 0f, 188.6f)
                curveTo(0f, 307.9f, 120.2f, 450.9f, 170.4f, 505.4f)
                curveTo(182.2f, 518.2f, 201.8f, 518.2f, 213.6f, 505.4f)
                curveTo(263.8f, 450.9f, 384f, 307.9f, 384f, 188.6f)
                curveTo(384f, 84.4f, 298f, 0f, 192f, 0f)
                close()
            }
        }.build()
        return _MapMarker!!
    }

@Suppress("ObjectPropertyName")
private var _MapMarker: ImageVector? = null
