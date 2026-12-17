package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FlipCameraIos: ImageVector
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
                lineTo(15f, 3f)
                horizontalLineTo(9f)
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
                moveToRelative(-8f, 13f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                horizontalLineTo(5f)
                lineToRelative(2.5f, -2.5f)
                lineTo(10f, 13f)
                horizontalLineTo(8f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                curveToRelative(0.58f, 0f, 1.13f, -0.13f, 1.62f, -0.35f)
                lineToRelative(0.74f, 0.74f)
                curveToRelative(-0.71f, 0.37f, -1.5f, 0.61f, -2.36f, 0.61f)
                close()
                moveToRelative(4.5f, -2.5f)
                lineTo(14f, 13f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                curveToRelative(-0.58f, 0f, -1.13f, 0.13f, -1.62f, 0.35f)
                lineToRelative(-0.74f, -0.73f)
                curveTo(10.35f, 8.24f, 11.14f, 8f, 12f, 8f)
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
