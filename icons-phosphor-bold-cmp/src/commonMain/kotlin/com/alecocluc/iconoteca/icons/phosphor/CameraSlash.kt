package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CameraSlash: ImageVector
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
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineToRelative(4f, 4.37f)
                arcTo(28f, 28f, 0f, false, false, 20f, 80f)
                verticalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(195.42f)
                lineToRelative(3.7f, 4.07f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveToRelative(49.35f, 90f)
                lineTo(136f, 154.64f)
                arcToRelative(24f, 24f, 0f, false, true, -29.77f, -32.75f)
                close()
                moveTo(48f, 196f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(64.51f)
                lineToRelative(24.92f, 27.41f)
                arcToRelative(48f, 48f, 0f, false, false, 63.34f, 69.67f)
                lineTo(173.6f, 196f)
                close()
                moveTo(236f, 80f)
                verticalLineToRelative(94.14f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, -10f, -5.34f)
                lineTo(153.57f, 52f)
                horizontalLineTo(102.06f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, 10f, 5.34f)
                lineTo(182.42f, 52f)
                horizontalLineTo(208f)
                arcTo(28f, 28f, 0f, false, true, 236f, 80f)
                close()
            }
        }.build()
        return _CameraSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CameraSlash: ImageVector? = null
