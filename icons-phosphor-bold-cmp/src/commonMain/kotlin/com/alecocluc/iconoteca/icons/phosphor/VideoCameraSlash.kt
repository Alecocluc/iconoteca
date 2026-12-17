package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.VideoCameraSlash: ImageVector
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
                moveTo(249.45f, 69.31f)
                arcToRelative(12f, 12f, 0f, false, false, -12.51f, 1f)
                lineTo(212f, 88.43f)
                verticalLineTo(72f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(123.88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(188f)
                verticalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 4.46f, 9.33f)
                curveToRelative(0.15f, 0.13f, 0.31f, 0.25f, 0.48f, 0.38f)
                lineToRelative(44f, 32f)
                arcTo(12f, 12f, 0f, false, false, 256f, 176f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 249.45f, 69.31f)
                close()
                moveTo(232f, 152.43f)
                lineToRelative(-20f, -14.54f)
                verticalLineTo(118.11f)
                lineToRelative(20f, -14.54f)
                close()
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(42.69f, 52f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 72f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(180.87f)
                lineToRelative(18.25f, 20.07f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(36f, 180f)
                verticalLineTo(76f)
                horizontalLineTo(64.51f)
                lineToRelative(94.55f, 104f)
                close()
            }
        }.build()
        return _VideoCameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraSlash: ImageVector? = null
