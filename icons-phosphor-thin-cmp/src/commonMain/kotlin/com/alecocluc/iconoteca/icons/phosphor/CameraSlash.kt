package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CameraSlash: ImageVector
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
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(60.78f, 60f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 80f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(199f)
                lineToRelative(6.08f, 6.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveToRelative(97.58f, 119.23f)
                arcTo(31.69f, 31.69f, 0f, false, true, 128f, 164f)
                arcToRelative(32f, 32f, 0f, false, true, -22.48f, -54.78f)
                close()
                moveTo(48f, 204f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 48f, 68f)
                horizontalLineToRelative(20f)
                lineToRelative(32.09f, 35.3f)
                arcToRelative(40f, 40f, 0f, false, false, 53.79f, 59.16f)
                lineTo(191.69f, 204f)
                close()
                moveTo(228f, 80f)
                verticalLineTo(186f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -3.32f, -1.78f)
                lineTo(157.85f, 44f)
                horizontalLineTo(98.13f)
                lineToRelative(-0.82f, 1.23f)
                arcToRelative(4f, 4f, 0f, true, true, -6.65f, -4.44f)
                lineToRelative(2f, -3f)
                arcTo(4f, 4f, 0f, false, true, 96f, 36f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 3.33f, 1.78f)
                lineTo(178.13f, 60f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 80f)
                close()
            }
        }.build()
        return _CameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CameraSlash: ImageVector? = null
