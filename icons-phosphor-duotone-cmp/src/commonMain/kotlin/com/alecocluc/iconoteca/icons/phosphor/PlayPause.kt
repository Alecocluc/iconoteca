package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PlayPause: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(132.37f, 134.59f)
                lineTo(44.18f, 190.74f)
                arcTo(7.91f, 7.91f, 0f, false, true, 32f, 184.15f)
                verticalLineTo(71.85f)
                arcToRelative(7.91f, 7.91f, 0f, false, true, 12.18f, -6.59f)
                lineToRelative(88.19f, 56.15f)
                arcTo(7.8f, 7.8f, 0f, false, true, 132.37f, 134.59f)
                close()
            }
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
                moveToRelative(-80f, 72f)
                arcToRelative(15.76f, 15.76f, 0f, false, true, -7.33f, 13.34f)
                lineTo(48.48f, 197.49f)
                arcTo(15.91f, 15.91f, 0f, false, true, 24f, 184.15f)
                verticalLineTo(71.85f)
                arcTo(15.91f, 15.91f, 0f, false, true, 48.48f, 58.51f)
                lineToRelative(88.19f, 56.15f)
                arcTo(15.76f, 15.76f, 0f, false, true, 144f, 128f)
                close()
                moveToRelative(-16.18f, 0f)
                lineTo(40f, 72.08f)
                verticalLineTo(183.93f)
                close()
            }
        }.build()
        return _PlayPause!!
    }

@Suppress("ObjectPropertyName")
private var _PlayPause: ImageVector? = null
