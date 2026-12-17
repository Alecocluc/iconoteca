package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.VideoCameraSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 72f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcTo(8f, 8f, 0f, false, true, 200f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.77f, 73f)
                arcToRelative(8f, 8f, 0f, false, false, -8.21f, 0.39f)
                lineTo(208f, 97.05f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(113.06f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(192f)
                verticalLineToRelative(87.63f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(159f)
                lineToRelative(35.56f, 23.71f)
                arcTo(8f, 8f, 0f, false, false, 248f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 251.77f, 73f)
                close()
                moveTo(240f, 161.05f)
                lineToRelative(-32f, -21.33f)
                verticalLineTo(116.28f)
                lineTo(240f, 95f)
                close()
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(51.73f, 56f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 72f)
                verticalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(182.64f)
                lineToRelative(19.44f, 21.38f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(32f, 184f)
                verticalLineTo(72f)
                horizontalLineTo(66.28f)
                lineTo(168.1f, 184f)
                close()
            }
        }.build()
        return _VideoCameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraSlash: ImageVector? = null
