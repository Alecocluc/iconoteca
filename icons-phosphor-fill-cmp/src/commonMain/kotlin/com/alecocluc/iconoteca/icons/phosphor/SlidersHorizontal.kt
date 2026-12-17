package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SlidersHorizontal: ImageVector
    get() {
        if (_SlidersHorizontal != null) {
            return _SlidersHorizontal!!
        }
        _SlidersHorizontal = ImageVector.Builder(
            name = "SlidersHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(77.17f)
                arcToRelative(28f, 28f, 0f, false, true, 53.66f, 0f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(130.83f)
                arcToRelative(28f, 28f, 0f, false, true, -53.66f, 0f)
                horizontalLineTo(40f)
                arcTo(8f, 8f, 0f, false, true, 32f, 80f)
                close()
                moveToRelative(184f, 88f)
                horizontalLineTo(194.83f)
                arcToRelative(28f, 28f, 0f, false, false, -53.66f, 0f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(141.17f)
                arcToRelative(28f, 28f, 0f, false, false, 53.66f, 0f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _SlidersHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SlidersHorizontal: ImageVector? = null
