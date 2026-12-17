package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.VideoCameraSlash: ImageVector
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
                moveTo(249.89f, 76.47f)
                arcToRelative(4f, 4f, 0f, false, false, -4.11f, 0.2f)
                lineTo(204f, 104.53f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(113.06f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(87.63f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-8.16f)
                lineToRelative(41.78f, 27.86f)
                arcTo(4f, 4f, 0f, false, false, 252f, 176f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, false, 249.89f, 76.47f)
                close()
                moveTo(244f, 168.53f)
                lineToRelative(-40f, -26.67f)
                verticalLineTo(114.14f)
                lineToRelative(40f, -26.67f)
                close()
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(60.78f, 60f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 72f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(184.41f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(32f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(68.05f)
                lineTo(177.14f, 188f)
                close()
            }
        }.build()
        return _VideoCameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraSlash: ImageVector? = null
