package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleMotorcycle20: ImageVector
    get() {
        if (_VehicleMotorcycle20 != null) {
            return _VehicleMotorcycle20!!
        }
        _VehicleMotorcycle20 = ImageVector.Builder(
            name = "VehicleMotorcycle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.13f)
                curveToRelative(0.2f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(1.39f, 2.78f)
                arcTo(2f, 2f, 0f, false, false, 12f, 7f)
                horizontalLineToRelative(-0.65f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.13f, 1.93f)
                lineTo(7.7f, 10f)
                horizontalLineTo(4f)
                arcToRelative(3f, 3f, 0f, true, false, 2.83f, 4f)
                horizontalLineToRelative(1.93f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11f, 12.62f)
                lineToRelative(0.3f, -0.62f)
                horizontalLineTo(6.84f)
                arcToRelative(3f, 3f, 0f, false, false, -0.6f, -1f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.84f, -1.2f)
                lineToRelative(0.39f, 0.78f)
                arcToRelative(3f, 3f, 0f, true, false, 0.9f, -0.45f)
                lineToRelative(-0.6f, -1.19f)
                arcTo(2f, 2f, 0f, false, false, 15f, 9f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, false, -1.84f, 1.2f)
                lineToRelative(-1.19f, -2.37f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.63f, 3f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(5.19f, 8.5f)
                lineToRelative(0.86f, 1.72f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, -0.44f)
                lineToRelative(-0.87f, -1.74f)
                arcTo(2f, 2f, 0f, false, true, 18f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, -3.31f, -1.5f)
                close()
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(2f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _VehicleMotorcycle20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleMotorcycle20: ImageVector? = null
