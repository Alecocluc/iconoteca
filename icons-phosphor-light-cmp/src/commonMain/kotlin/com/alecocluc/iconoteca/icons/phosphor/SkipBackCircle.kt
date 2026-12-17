package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SkipBackCircle: ImageVector
    get() {
        if (_SkipBackCircle != null) {
            return _SkipBackCircle!!
        }
        _SkipBackCircle = ImageVector.Builder(
            name = "SkipBackCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(162.91f, 82.75f)
                arcToRelative(6f, 6f, 0f, false, false, -6.09f, 0.16f)
                lineTo(102f, 117.17f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(138.83f)
                lineToRelative(54.82f, 34.26f)
                arcTo(6f, 6f, 0f, false, false, 166f, 168f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 162.91f, 82.75f)
                close()
                moveTo(154f, 157.17f)
                lineTo(107.32f, 128f)
                lineTo(154f, 98.83f)
                close()
            }
        }.build()
        return _SkipBackCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBackCircle: ImageVector? = null
