package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCableCar28: ImageVector
    get() {
        if (_VehicleCableCar28 != null) {
            return _VehicleCableCar28!!
        }
        _VehicleCableCar28 = ImageVector.Builder(
            name = "VehicleCableCar28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.15f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.2f, 1.5f)
                lineTo(17.5f, 5.53f)
                verticalLineToRelative(3.71f)
                curveToRelative(0f, 0.64f, -0.19f, 1.24f, -0.51f, 1.75f)
                horizontalLineToRelative(2.26f)
                arcTo(3.75f, 3.75f, 0f, false, true, 23f, 14.75f)
                verticalLineToRelative(7.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 25f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 22.25f)
                verticalLineToRelative(-7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 8.75f, 11f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(5.74f)
                lineTo(2.85f, 7.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.2f, -1.48f)
                lineTo(16f, 4.23f)
                verticalLineToRelative(-0.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.28f)
                lineTo(25.15f, 3f)
                close()
                moveTo(21.5f, 14.76f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(8.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-3.75f)
                close()
                moveTo(6.5f, 20f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(20f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _VehicleCableCar28!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCableCar28: ImageVector? = null
