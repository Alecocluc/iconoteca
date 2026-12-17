package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PlayPause: ImageVector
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
                moveTo(184f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 224f, 56f)
                close()
                moveToRelative(-87.33f, 58.66f)
                lineTo(48.48f, 58.51f)
                arcTo(15.91f, 15.91f, 0f, false, false, 24f, 71.85f)
                verticalLineToRelative(112.3f)
                arcTo(15.83f, 15.83f, 0f, false, false, 32.23f, 198f)
                arcToRelative(15.95f, 15.95f, 0f, false, false, 16.25f, -0.53f)
                lineToRelative(88.19f, -56.15f)
                arcToRelative(15.8f, 15.8f, 0f, false, false, 0f, -26.68f)
                close()
            }
        }.build()
        return _PlayPause!!
    }

@Suppress("ObjectPropertyName")
private var _PlayPause: ImageVector? = null
