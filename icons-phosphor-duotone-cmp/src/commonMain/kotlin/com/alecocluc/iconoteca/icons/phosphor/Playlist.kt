package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Playlist: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 192f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 200f, 192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(40f)
                arcTo(8f, 8f, 0f, false, true, 32f, 64f)
                close()
                moveToRelative(8f, 72f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(72f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(135.66f, -57.7f)
                arcToRelative(8f, 8f, 0f, false, true, -10f, 5.36f)
                lineTo(208f, 122.75f)
                verticalLineTo(192f)
                arcToRelative(32.05f, 32.05f, 0f, true, true, -16f, -27.69f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 10.3f, -7.66f)
                lineToRelative(40f, 12f)
                arcTo(8f, 8f, 0f, false, true, 247.66f, 126.3f)
                close()
                moveTo(192f, 192f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 192f, 192f)
                close()
            }
        }.build()
        return _Playlist!!
    }

@Suppress("ObjectPropertyName")
private var _Playlist: ImageVector? = null
