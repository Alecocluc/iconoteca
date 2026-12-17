package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.VideoCameraSlash: ImageVector
    get() {
        if (_VideoCameraSlash != null) {
            return _VideoCameraSlash!!
        }
        _VideoCameraSlash = ImageVector.Builder(
            name = "VideoCameraSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineTo(182.64f, 200f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 32f, 56f)
                horizontalLineTo(51.73f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                close()
                moveTo(251.77f, 73f)
                arcToRelative(8f, 8f, 0f, false, false, -8.21f, 0.39f)
                lineToRelative(-32f, 21.34f)
                arcToRelative(8f, 8f, 0f, false, false, -3.56f, 6.65f)
                verticalLineToRelative(53.34f)
                arcToRelative(8f, 8f, 0f, false, false, 3.56f, 6.65f)
                lineToRelative(32f, 21.34f)
                arcTo(8f, 8f, 0f, false, false, 248f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 251.77f, 73f)
                close()
                moveToRelative(-73.69f, 74.46f)
                arcTo(8f, 8f, 0f, false, false, 192f, 142f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(113.06f)
                arcToRelative(8f, 8f, 0f, false, false, -5.92f, 13.38f)
                close()
            }
        }.build()
        return _VideoCameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraSlash: ImageVector? = null
