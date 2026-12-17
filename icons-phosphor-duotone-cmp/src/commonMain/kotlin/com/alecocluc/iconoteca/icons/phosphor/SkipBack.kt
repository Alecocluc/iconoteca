package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SkipBack: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 47.88f)
                verticalLineTo(208.12f)
                arcToRelative(8f, 8f, 0f, false, true, -12.19f, 6.65f)
                lineTo(59.7f, 134.65f)
                arcToRelative(7.83f, 7.83f, 0f, false, true, 0f, -13.3f)
                lineTo(187.81f, 41.23f)
                arcTo(8f, 8f, 0f, false, true, 200f, 47.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199.81f, 34f)
                arcToRelative(16f, 16f, 0f, false, false, -16.24f, 0.43f)
                lineTo(64f, 109.23f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(146.77f)
                lineToRelative(119.57f, 74.78f)
                arcTo(15.95f, 15.95f, 0f, false, false, 208f, 208.12f)
                verticalLineTo(47.88f)
                arcTo(15.86f, 15.86f, 0f, false, false, 199.81f, 34f)
                close()
                moveTo(192f, 208f)
                lineTo(64.16f, 128f)
                lineTo(192f, 48.07f)
                close()
            }
        }.build()
        return _SkipBack!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBack: ImageVector? = null
