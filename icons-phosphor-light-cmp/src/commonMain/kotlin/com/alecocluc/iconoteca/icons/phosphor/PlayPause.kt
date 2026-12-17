package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PlayPause: ImageVector
    get() {
        if (_PlayPause != null) {
            return _PlayPause!!
        }
        _PlayPause = ImageVector.Builder(
            name = "PlayPause",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 64f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(42f, -6f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 224f, 58f)
                close()
                moveToRelative(-82f, 70f)
                arcToRelative(13.77f, 13.77f, 0f, false, true, -6.41f, 11.65f)
                lineTo(47.41f, 195.8f)
                arcTo(13.91f, 13.91f, 0f, false, true, 26f, 184.15f)
                verticalLineTo(71.85f)
                arcTo(13.91f, 13.91f, 0f, false, true, 47.41f, 60.2f)
                lineToRelative(88.18f, 56.15f)
                arcTo(13.77f, 13.77f, 0f, false, true, 142f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(1.77f, 1.77f, 0f, false, false, -0.85f, -1.53f)
                lineTo(41f, 70.32f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -1f, -0.32f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, -1f, 0.25f)
                arcToRelative(1.76f, 1.76f, 0f, false, false, -1f, 1.6f)
                verticalLineToRelative(112.3f)
                arcToRelative(1.76f, 1.76f, 0f, false, false, 1f, 1.6f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 2f, -0.07f)
                lineToRelative(88.19f, -56.15f)
                arcTo(1.77f, 1.77f, 0f, false, false, 130f, 128f)
                close()
            }
        }.build()
        return _PlayPause!!
    }

@Suppress("ObjectPropertyName")
private var _PlayPause: ImageVector? = null
