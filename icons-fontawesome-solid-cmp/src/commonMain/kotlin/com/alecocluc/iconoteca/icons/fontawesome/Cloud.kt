package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cloud: ImageVector
    get() {
        if (_Cloud != null) {
            return _Cloud!!
        }
        _Cloud = ImageVector.Builder(
            name = "Cloud",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 336f)
                curveToRelative(0f, 79.5f, 64.5f, 144f, 144f, 144f)
                lineToRelative(304f, 0f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                curveToRelative(0f, -51.6f, -30.5f, -96.1f, -74.5f, -116.3f)
                curveToRelative(6.7f, -13.1f, 10.5f, -28f, 10.5f, -43.7f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                curveToRelative(-17.7f, 0f, -34.2f, 4.8f, -48.4f, 13.1f)
                curveToRelative(-24.1f, -45.8f, -72.2f, -77.1f, -127.6f, -77.1f)
                curveToRelative(-79.5f, 0f, -144f, 64.5f, -144f, 144f)
                curveToRelative(0f, 8f, 0.7f, 15.9f, 1.9f, 23.5f)
                curveToRelative(-56.9f, 19.2f, -97.9f, 73.1f, -97.9f, 136.5f)
                close()
            }
        }.build()
        return _Cloud!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud: ImageVector? = null
