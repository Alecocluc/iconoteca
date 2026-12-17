package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SkipBack: ImageVector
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
                moveTo(198.84f, 35.77f)
                arcToRelative(14f, 14f, 0f, false, false, -14.21f, 0.37f)
                lineTo(62f, 112.83f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(143.16f)
                lineToRelative(122.63f, 76.7f)
                arcToRelative(14f, 14f, 0f, false, false, 14.21f, 0.37f)
                arcTo(13.69f, 13.69f, 0f, false, false, 206f, 208.12f)
                verticalLineTo(47.88f)
                arcTo(13.69f, 13.69f, 0f, false, false, 198.84f, 35.77f)
                close()
                moveTo(194f, 208.12f)
                arcToRelative(1.79f, 1.79f, 0f, false, true, -1f, 1.62f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -0.05f)
                lineTo(62.88f, 129.56f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, 0f, -3.12f)
                lineTo(191f, 46.31f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -0.31f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, 1f, 0.26f)
                arcToRelative(1.79f, 1.79f, 0f, false, true, 1f, 1.62f)
                close()
            }
        }.build()
        return _SkipBack!!
    }

@Suppress("ObjectPropertyName")
private var _SkipBack: ImageVector? = null
