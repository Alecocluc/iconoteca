package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CameraSlash: ImageVector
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
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(56.25f, 58f)
                horizontalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 26f, 80f)
                verticalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(198.07f)
                lineToRelative(5.49f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveToRelative(53.06f, 76.2f)
                lineToRelative(40.11f, 44.13f)
                arcTo(29.67f, 29.67f, 0f, false, true, 128f, 162f)
                arcToRelative(30f, 30f, 0f, false, true, -22.5f, -49.84f)
                close()
                moveTo(48f, 202f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(80f)
                arcTo(10f, 10f, 0f, false, true, 48f, 70f)
                horizontalLineTo(67.16f)
                lineToRelative(30.23f, 33.25f)
                arcToRelative(42f, 42f, 0f, false, false, 56.33f, 62f)
                lineTo(187.16f, 202f)
                close()
                moveTo(230f, 80f)
                verticalLineTo(186f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(80f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, -5f, -2.67f)
                lineTo(156.78f, 46f)
                horizontalLineTo(99.21f)
                lineToRelative(-0.23f, 0.34f)
                arcToRelative(6f, 6f, 0f, false, true, -10f, -6.65f)
                lineToRelative(2f, -3f)
                arcTo(6f, 6f, 0f, false, true, 96f, 34f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 5f, 2.67f)
                lineTo(179.21f, 58f)
                horizontalLineTo(208f)
                arcTo(22f, 22f, 0f, false, true, 230f, 80f)
                close()
            }
        }.build()
        return _CameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CameraSlash: ImageVector? = null
