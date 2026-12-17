package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GenderNonbinary: ImageVector
    get() {
        if (_GenderNonbinary != null) {
            return _GenderNonbinary!!
        }
        _GenderNonbinary = ImageVector.Builder(
            name = "GenderNonbinary",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 168f)
                arcToRelative(64f, 64f, 0f, true, true, -64f, -64f)
                arcTo(64f, 64f, 0f, false, true, 192f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 96.46f)
                verticalLineTo(62.13f)
                lineToRelative(27.88f, 16.73f)
                arcToRelative(8f, 8f, 0f, true, false, 8.24f, -13.72f)
                lineTo(143.55f, 48f)
                lineToRelative(28.57f, -17.14f)
                arcToRelative(8f, 8f, 0f, false, false, -8.24f, -13.72f)
                lineTo(128f, 38.67f)
                lineTo(92.12f, 17.14f)
                arcToRelative(8f, 8f, 0f, false, false, -8.24f, 13.72f)
                lineTo(112.45f, 48f)
                lineTo(83.88f, 65.14f)
                arcToRelative(8f, 8f, 0f, false, false, 8.24f, 13.72f)
                lineTo(120f, 62.13f)
                verticalLineTo(96.46f)
                arcToRelative(72f, 72f, 0f, true, false, 16f, 0f)
                close()
                moveTo(128f, 224f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, -56f)
                arcTo(56.06f, 56.06f, 0f, false, true, 128f, 224f)
                close()
            }
        }.build()
        return _GenderNonbinary!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNonbinary: ImageVector? = null
