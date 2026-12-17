package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CameraSlash: ImageVector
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
                moveTo(128f, 168f)
                arcToRelative(36f, 36f, 0f, false, true, -27.88f, -58.77f)
                lineTo(148f, 161.92f)
                arcTo(35.72f, 35.72f, 0f, false, true, 128f, 168f)
                close()
                moveTo(232f, 80f)
                verticalLineTo(186f)
                arcToRelative(8f, 8f, 0f, false, true, -13.92f, 5.38f)
                lineToRelative(-130f, -143f)
                arcToRelative(8f, 8f, 0f, false, true, -0.74f, -9.81f)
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
