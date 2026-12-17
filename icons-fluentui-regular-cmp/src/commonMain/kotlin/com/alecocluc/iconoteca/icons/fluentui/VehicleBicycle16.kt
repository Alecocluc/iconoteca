package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleBicycle16: ImageVector
    get() {
        if (_VehicleBicycle16 != null) {
            return _VehicleBicycle16!!
        }
        _VehicleBicycle16 = ImageVector.Builder(
            name = "VehicleBicycle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.12f)
                lineToRelative(0.53f, 2f)
                horizontalLineTo(6f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.2f)
                curveToRelative(0f, 0.05f, 0f, 0.1f, 0.02f, 0.15f)
                lineToRelative(-0.56f, 1.69f)
                arcTo(3f, 3f, 0f, true, false, 7f, 10.2f)
                lineToRelative(3.5f, -3.93f)
                lineToRelative(0.26f, 1f)
                arcToRelative(3f, 3f, 0f, true, false, 0.97f, -0.26f)
                lineToRelative(-1.24f, -4.64f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 2f)
                horizontalLineTo(8.5f)
                close()
                moveTo(4f, 8f)
                horizontalLineToRelative(0.14f)
                lineToRelative(-0.61f, 1.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, 0.66f)
                horizontalLineToRelative(1.94f)
                arcTo(2f, 2f, 0f, true, true, 4f, 8f)
                close()
                moveToRelative(0.7f, 1.5f)
                lineToRelative(0.39f, -1.18f)
                arcToRelative(2f, 2f, 0f, false, true, 0.85f, 1.18f)
                horizontalLineTo(4.69f)
                close()
                moveToRelative(0.71f, -2.15f)
                lineTo(5.86f, 6f)
                horizontalLineToRelative(3.53f)
                lineToRelative(-2.6f, 2.91f)
                arcToRelative(3.01f, 3.01f, 0f, false, false, -1.38f, -1.56f)
                close()
                moveToRelative(5.6f, 0.9f)
                lineToRelative(0.5f, 1.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.97f, -0.26f)
                lineTo(11.98f, 8f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, true, true, -0.98f, 0.26f)
                close()
            }
        }.build()
        return _VehicleBicycle16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBicycle16: ImageVector? = null
