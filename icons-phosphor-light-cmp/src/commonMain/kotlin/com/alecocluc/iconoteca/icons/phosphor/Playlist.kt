package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Playlist: ImageVector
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
                moveTo(34f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcTo(6f, 6f, 0f, false, true, 34f, 64f)
                close()
                moveToRelative(6f, 70f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(72f, 52f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(133.75f, -60.28f)
                arcToRelative(6f, 6f, 0f, false, true, -7.48f, 4f)
                lineTo(206f, 120.06f)
                verticalLineTo(192f)
                arcToRelative(30f, 30f, 0f, true, true, -12f, -24f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 7.72f, -5.75f)
                lineToRelative(40f, 12f)
                arcTo(6f, 6f, 0f, false, true, 245.75f, 125.72f)
                close()
                moveTo(194f, 192f)
                arcToRelative(18f, 18f, 0f, true, false, -18f, 18f)
                arcTo(18f, 18f, 0f, false, false, 194f, 192f)
                close()
            }
        }.build()
        return _Playlist!!
    }

@Suppress("ObjectPropertyName")
private var _Playlist: ImageVector? = null
