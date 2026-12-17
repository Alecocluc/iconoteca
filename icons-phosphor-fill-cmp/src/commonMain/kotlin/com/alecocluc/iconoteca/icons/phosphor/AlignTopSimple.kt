package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AlignTopSimple: ImageVector
    get() {
        if (_AlignTopSimple != null) {
            return _AlignTopSimple!!
        }
        _AlignTopSimple = ImageVector.Builder(
            name = "AlignTopSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 32f)
                close()
                moveTo(160f, 56f)
                horizontalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 80f, 72f)
                verticalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 160f, 56f)
                close()
            }
        }.build()
        return _AlignTopSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTopSimple: ImageVector? = null
