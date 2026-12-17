package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CameraSlash: ImageVector
    get() {
        if (_CameraSlash != null) {
            return _CameraSlash!!
        }
        _CameraSlash = ImageVector.Builder(
            name = "CameraSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 64f)
                horizontalLineTo(176f)
                lineTo(160f, 40f)
                horizontalLineTo(96f)
                lineTo(80f, 64f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 80f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 208f, 64f)
                close()
                moveTo(128f, 168f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(51.73f, 56f)
                horizontalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 24f, 80f)
                verticalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(197.19f)
                lineToRelative(4.89f, 5.38f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveToRelative(51.66f, 80.61f)
                lineToRelative(37f, 40.69f)
                arcTo(27.71f, 27.71f, 0f, false, true, 128f, 160f)
                arcToRelative(28f, 28f, 0f, false, true, -22.42f, -44.77f)
                close()
                moveTo(48f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(66.28f)
                lineToRelative(28.41f, 31.26f)
                arcTo(44f, 44f, 0f, false, false, 128f, 176f)
                arcToRelative(44.21f, 44.21f, 0f, false, false, 25.44f, -8.12f)
                lineTo(182.64f, 200f)
                close()
                moveTo(232f, 80f)
                verticalLineTo(186f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -6.65f, -3.56f)
                lineTo(155.71f, 48f)
                horizontalLineTo(100.24f)
                arcToRelative(8f, 8f, 0f, false, true, -12.91f, -9.42f)
                lineToRelative(2f, -3f)
                arcTo(8f, 8f, 0f, false, true, 96f, 32f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 6.66f, 3.56f)
                lineTo(180.28f, 56f)
                horizontalLineTo(208f)
                arcTo(24f, 24f, 0f, false, true, 232f, 80f)
                close()
            }
        }.build()
        return _CameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CameraSlash: ImageVector? = null
