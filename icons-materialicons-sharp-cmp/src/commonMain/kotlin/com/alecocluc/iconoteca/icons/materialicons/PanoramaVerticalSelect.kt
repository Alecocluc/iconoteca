package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PanoramaVerticalSelect: ImageVector
    get() {
        if (_PanoramaVerticalSelect != null) {
            return _PanoramaVerticalSelect!!
        }
        _PanoramaVerticalSelect = ImageVector.Builder(
            name = "PanoramaVerticalSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.49f, 11.99f)
                curveToRelative(0f, -5.25f, 1.54f, -9.01f, 1.92f, -10f)
                horizontalLineTo(3.59f)
                curveToRelative(0.76f, 2.16f, 1.9f, 5.21f, 1.9f, 10f)
                curveToRelative(0f, 4.78f, -1.17f, 7.91f, -1.9f, 10f)
                horizontalLineTo(20.4f)
                curveToRelative(-0.74f, -2.08f, -1.91f, -5.23f, -1.91f, -10f)
                close()
            }
        }.build()
        return _PanoramaVerticalSelect!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaVerticalSelect: ImageVector? = null
