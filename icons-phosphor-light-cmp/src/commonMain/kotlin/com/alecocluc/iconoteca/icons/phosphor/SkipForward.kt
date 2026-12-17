package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SkipForward: ImageVector
    get() {
        if (_SkipForward != null) {
            return _SkipForward!!
        }
        _SkipForward = ImageVector.Builder(
            name = "SkipForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(72.84f)
                lineTo(71.37f, 36.14f)
                arcToRelative(14f, 14f, 0f, false, false, -14.21f, -0.37f)
                arcTo(13.69f, 13.69f, 0f, false, false, 50f, 47.88f)
                verticalLineTo(208.12f)
                arcToRelative(13.69f, 13.69f, 0f, false, false, 7.16f, 12.11f)
                arcToRelative(14f, 14f, 0f, false, false, 14.21f, -0.37f)
                lineTo(194f, 143.17f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 200f, 34f)
                close()
                moveToRelative(-6.88f, 95.56f)
                lineTo(65f, 209.69f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 0.05f)
                arcToRelative(1.79f, 1.79f, 0f, false, true, -1f, -1.62f)
                verticalLineTo(47.88f)
                arcToRelative(1.79f, 1.79f, 0f, false, true, 1f, -1.62f)
                arcTo(2.1f, 2.1f, 0f, false, true, 64f, 46f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, 0.31f)
                lineToRelative(128.12f, 80.13f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, 0f, 3.12f)
                close()
            }
        }.build()
        return _SkipForward!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForward: ImageVector? = null
