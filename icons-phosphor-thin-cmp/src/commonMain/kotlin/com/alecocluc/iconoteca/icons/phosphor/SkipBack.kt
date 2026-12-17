package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SkipBack: ImageVector
    get() {
        if (_SkipBack != null) {
            return _SkipBack!!
        }
        _SkipBack = ImageVector.Builder(
            name = "SkipBack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.87f, 37.52f)
                arcToRelative(12f, 12f, 0f, false, false, -12.18f, 0.32f)
                lineTo(60f, 116.44f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(139.56f)
                lineToRelative(125.69f, 78.6f)
                arcToRelative(12f, 12f, 0f, false, false, 12.18f, 0.32f)
                arcTo(11.69f, 11.69f, 0f, false, false, 204f, 208.12f)
                verticalLineTo(47.88f)
                arcTo(11.69f, 11.69f, 0f, false, false, 197.87f, 37.52f)
                close()
                moveTo(196f, 208.12f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -2f, 3.37f)
                arcToRelative(4f, 4f, 0f, false, true, -4.06f, -0.11f)
                lineTo(61.82f, 131.26f)
                arcToRelative(3.83f, 3.83f, 0f, false, true, 0f, -6.52f)
                lineTo(189.94f, 44.62f)
                arcToRelative(4f, 4f, 0f, false, true, 2.11f, -0.62f)
                arcToRelative(4f, 4f, 0f, false, true, 1.95f, 0.51f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 2f, 3.37f)
                close()
            }
        }.build()
        return _SkipBack!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBack: ImageVector? = null
