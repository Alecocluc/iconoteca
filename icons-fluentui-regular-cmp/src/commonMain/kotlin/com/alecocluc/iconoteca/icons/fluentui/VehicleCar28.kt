package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCar28: ImageVector
    get() {
        if (_VehicleCar28 != null) {
            return _VehicleCar28!!
        }
        _VehicleCar28 = ImageVector.Builder(
            name = "VehicleCar28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 16.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(21f, 15.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(-9.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(-6.52f, -7f)
                lineToRelative(-0.28f, 1.12f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 13.25f)
                verticalLineToRelative(9f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 25f)
                horizontalLineToRelative(1f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(1f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21.25f, 25f)
                horizontalLineToRelative(1f)
                arcTo(2.75f, 2.75f, 0f, false, false, 25f, 22.25f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.24f, -0.82f, -2.29f, -1.95f, -2.63f)
                lineToRelative(-0.28f, -1.12f)
                horizontalLineToRelative(0.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(22.4f)
                lineToRelative(-0.6f, -2.41f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.64f, -2.84f)
                horizontalLineTo(9.84f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.2f, 5.59f)
                lineTo(5.6f, 8f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.98f)
                close()
                moveToRelative(4.61f, -5.25f)
                horizontalLineToRelative(8.32f)
                curveToRelative(1.03f, 0f, 1.93f, 0.7f, 2.18f, 1.7f)
                lineToRelative(1.14f, 4.55f)
                horizontalLineTo(6.52f)
                lineToRelative(1.14f, -4.55f)
                curveToRelative(0.25f, -1f, 1.15f, -1.7f, 2.18f, -1.7f)
                close()
                moveToRelative(10.16f, 18f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(-12f, -1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                close()
                moveTo(5.75f, 12f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _VehicleCar28!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCar28: ImageVector? = null
