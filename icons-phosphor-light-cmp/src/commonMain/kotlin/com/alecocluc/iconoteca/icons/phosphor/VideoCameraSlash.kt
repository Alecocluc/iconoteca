package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.VideoCameraSlash: ImageVector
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
                moveTo(250.83f, 74.71f)
                arcToRelative(6f, 6f, 0f, false, false, -6.16f, 0.3f)
                lineTo(206f, 100.79f)
                verticalLineTo(72f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(113.06f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(87.63f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-4.42f)
                lineTo(244.67f, 181f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, -5f)
                verticalLineTo(80f)
                arcTo(6f, 6f, 0f, false, false, 250.83f, 74.71f)
                close()
                moveTo(242f, 164.79f)
                lineToRelative(-36f, -24f)
                verticalLineTo(115.21f)
                lineToRelative(36f, -24f)
                close()
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(56.25f, 58f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 72f)
                verticalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(183.53f)
                lineToRelative(20f, 22f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(32f, 186f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(67.16f)
                lineTo(172.62f, 186f)
                close()
            }
        }.build()
        return _VideoCameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraSlash: ImageVector? = null
