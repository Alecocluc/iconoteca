package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PlayPause: ImageVector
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
                moveTo(180f, 64f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(44f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 224f, 60f)
                close()
                moveToRelative(-84f, 68f)
                arcToRelative(11.76f, 11.76f, 0f, false, true, -5.48f, 10f)
                lineTo(46.33f, 194.12f)
                arcToRelative(12f, 12f, 0f, false, true, -12.18f, 0.39f)
                arcTo(11.66f, 11.66f, 0f, false, true, 28f, 184.15f)
                verticalLineTo(71.85f)
                arcToRelative(11.66f, 11.66f, 0f, false, true, 6.15f, -10.36f)
                arcToRelative(12f, 12f, 0f, false, true, 12.18f, 0.39f)
                lineTo(134.52f, 118f)
                arcTo(11.76f, 11.76f, 0f, false, true, 140f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(3.77f, 3.77f, 0f, false, false, -1.78f, -3.22f)
                lineTo(42f, 68.63f)
                arcTo(3.94f, 3.94f, 0f, false, false, 39.91f, 68f)
                arcToRelative(4f, 4f, 0f, false, false, -1.91f, 0.5f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, -2f, 3.35f)
                verticalLineToRelative(112.3f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, 2f, 3.35f)
                arcToRelative(3.91f, 3.91f, 0f, false, false, 4f, -0.13f)
                lineToRelative(88.18f, -56.15f)
                arcTo(3.77f, 3.77f, 0f, false, false, 132f, 128f)
                close()
            }
        }.build()
        return _PlayPause!!
    }

@Suppress("ObjectPropertyName")
private var _PlayPause: ImageVector? = null
