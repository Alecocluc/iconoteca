package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PanoramaHorizontalSelect: ImageVector
    get() {
        if (_PanoramaHorizontalSelect != null) {
            return _PanoramaHorizontalSelect!!
        }
        _PanoramaHorizontalSelect = ImageVector.Builder(
            name = "PanoramaHorizontalSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                curveToRelative(-5.25f, 0f, -9.01f, -1.54f, -10f, -1.92f)
                verticalLineTo(20.4f)
                curveToRelative(2.16f, -0.76f, 5.21f, -1.9f, 10f, -1.9f)
                curveToRelative(4.78f, 0f, 7.91f, 1.17f, 10f, 1.9f)
                verticalLineTo(3.6f)
                curveToRelative(-2.09f, 0.73f, -5.23f, 1.9f, -10f, 1.9f)
                close()
            }
        }.build()
        return _PanoramaHorizontalSelect!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaHorizontalSelect: ImageVector? = null
