package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SkipBackCircle: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(165.82f, 77.5f)
                arcToRelative(12f, 12f, 0f, false, false, -12.18f, 0.32f)
                lineTo(108f, 106.35f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(149.65f)
                lineToRelative(45.64f, 28.53f)
                arcTo(12f, 12f, 0f, false, false, 172f, 168f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 165.82f, 77.5f)
                close()
                moveTo(148f, 146.35f)
                lineTo(118.64f, 128f)
                lineTo(148f, 109.65f)
                close()
            }
        }.build()
        return _SkipBackCircle!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBackCircle: ImageVector? = null
