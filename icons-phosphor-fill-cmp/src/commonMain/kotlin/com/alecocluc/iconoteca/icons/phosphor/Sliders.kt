package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Sliders: ImageVector
    get() {
        if (_Sliders != null) {
            return _Sliders!!
        }
        _Sliders = ImageVector.Builder(
            name = "Sliders",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84f, 136f)
                arcToRelative(28f, 28f, 0f, false, true, -20f, 26.83f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(162.83f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, -53.66f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(69.17f)
                arcTo(28f, 28f, 0f, false, true, 84f, 136f)
                close()
                moveToRelative(52f, -74.83f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(61.17f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 53.66f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(114.83f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -53.66f)
                close()
                moveToRelative(72f, 80f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(141.17f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 53.66f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(194.83f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -53.66f)
                close()
            }
        }.build()
        return _Sliders!!
    }

@Suppress("ObjectPropertyName")
private var _Sliders: ImageVector? = null
