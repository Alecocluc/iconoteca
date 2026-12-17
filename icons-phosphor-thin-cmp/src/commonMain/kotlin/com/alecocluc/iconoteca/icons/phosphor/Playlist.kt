package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Playlist: ImageVector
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
                moveTo(36f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 64f)
                close()
                moveToRelative(4f, 68f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(72f, 56f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(131.83f, -62.85f)
                arcToRelative(4f, 4f, 0f, false, true, -5f, 2.68f)
                lineTo(204f, 117.38f)
                verticalLineTo(192f)
                arcToRelative(28f, 28f, 0f, true, true, -8f, -19.57f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 5.15f, -3.83f)
                lineToRelative(40f, 12f)
                arcTo(4f, 4f, 0f, false, true, 243.83f, 125.15f)
                close()
                moveTo(196f, 192f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 196f, 192f)
                close()
            }
        }.build()
        return _Playlist!!
    }

@Suppress("ObjectPropertyName")
private var _Playlist: ImageVector? = null
