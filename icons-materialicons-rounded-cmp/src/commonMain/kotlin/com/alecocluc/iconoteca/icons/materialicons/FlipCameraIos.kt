package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FlipCameraIos: ImageVector
    get() {
        if (_FlipCameraIos != null) {
            return _FlipCameraIos!!
        }
        _FlipCameraIos = ImageVector.Builder(
            name = "FlipCameraIos",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 5f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(-1.24f, -1.35f)
                arcTo(1.99f, 1.99f, 0f, false, false, 14.12f, 3f)
                horizontalLineTo(9.88f)
                curveToRelative(-0.56f, 0f, -1.1f, 0.24f, -1.48f, 0.65f)
                lineTo(7.17f, 5f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-6.33f, 12.7f)
                curveToRelative(-0.52f, 0.19f, -1.08f, 0.3f, -1.67f, 0.3f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                horizontalLineTo(5f)
                lineToRelative(2.5f, -2.5f)
                lineTo(10f, 13f)
                horizontalLineTo(8f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                curveToRelative(0.46f, 0f, 0.91f, -0.08f, 1.32f, -0.23f)
                arcToRelative(0.498f, 0.498f, 0f, true, true, 0.35f, 0.93f)
                close()
                moveToRelative(2.83f, -2.2f)
                lineTo(14f, 13f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                curveToRelative(-0.46f, 0f, -0.91f, 0.08f, -1.32f, 0.23f)
                arcToRelative(0.498f, 0.498f, 0f, true, true, -0.35f, -0.93f)
                curveToRelative(0.52f, -0.19f, 1.08f, -0.3f, 1.67f, -0.3f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                horizontalLineToRelative(2f)
                lineToRelative(-2.5f, 2.5f)
                close()
            }
        }.build()
        return _FlipCameraIos!!
    }

@Suppress("ObjectPropertyName")
private var _FlipCameraIos: ImageVector? = null
