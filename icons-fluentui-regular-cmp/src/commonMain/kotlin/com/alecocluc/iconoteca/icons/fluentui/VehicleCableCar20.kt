package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCableCar20: ImageVector
    get() {
        if (_VehicleCableCar20 != null) {
            return _VehicleCableCar20!!
        }
        _VehicleCableCar20 = ImageVector.Builder(
            name = "VehicleCableCar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.43f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.14f, 1f)
                lineTo(12f, 4.74f)
                verticalLineTo(6f)
                curveToRelative(0f, 0.77f, -0.29f, 1.47f, -0.76f, 2f)
                horizontalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4.87f)
                lineTo(2.57f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.14f, -1f)
                lineTo(11f, 3.86f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(0.23f)
                lineTo(17.43f, 3f)
                close()
                moveTo(15f, 11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-2f)
                close()
                moveTo(5f, 14f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _VehicleCableCar20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCableCar20: ImageVector? = null
