package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PlayPause: ImageVector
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
                moveTo(188f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(36f, -12f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 224f, 52f)
                close()
                moveToRelative(-76f, 76f)
                arcToRelative(19.71f, 19.71f, 0f, false, true, -9.19f, 16.71f)
                lineTo(50.63f, 200.87f)
                arcTo(19.91f, 19.91f, 0f, false, true, 20f, 184.15f)
                verticalLineTo(71.85f)
                arcTo(19.91f, 19.91f, 0f, false, true, 50.63f, 55.13f)
                lineToRelative(88.18f, 56.16f)
                arcTo(19.71f, 19.71f, 0f, false, true, 148f, 128f)
                close()
                moveToRelative(-27.62f, 0f)
                lineTo(44f, 79.37f)
                verticalLineToRelative(97.26f)
                close()
            }
        }.build()
        return _PlayPause!!
    }

@Suppress("ObjectPropertyName")
private var _PlayPause: ImageVector? = null
