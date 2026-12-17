package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Playlist: ImageVector
    get() {
        if (_Playlist != null) {
            return _Playlist!!
        }
        _Playlist = ImageVector.Builder(
            name = "Playlist",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 28f, 64f)
                close()
                moveToRelative(12f, 76f)
                horizontalLineTo(156f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(68f, 40f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(143.49f, -52.55f)
                arcToRelative(12f, 12f, 0f, false, true, -14.94f, 8f)
                lineTo(212f, 128.13f)
                verticalLineTo(192f)
                arcToRelative(36f, 36f, 0f, true, true, -24f, -33.94f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 15.45f, -11.49f)
                lineToRelative(40f, 12f)
                arcTo(12f, 12f, 0f, false, true, 251.49f, 127.45f)
                close()
                moveTo(188f, 192f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 188f, 192f)
                close()
            }
        }.build()
        return _Playlist!!
    }

@Suppress("ObjectPropertyName")
private var _Playlist: ImageVector? = null
