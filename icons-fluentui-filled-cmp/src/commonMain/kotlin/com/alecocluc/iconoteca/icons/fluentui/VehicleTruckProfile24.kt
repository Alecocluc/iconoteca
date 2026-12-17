package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTruckProfile24: ImageVector
    get() {
        if (_VehicleTruckProfile24 != null) {
            return _VehicleTruckProfile24!!
        }
        _VehicleTruckProfile24 = ImageVector.Builder(
            name = "VehicleTruckProfile24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.25f)
                curveTo(2f, 4.01f, 3f, 3f, 4.25f, 3f)
                horizontalLineToRelative(10f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.55f)
                curveToRelative(0.87f, 0f, 1.66f, 0.5f, 2.03f, 1.29f)
                lineToRelative(1.7f, 3.58f)
                curveToRelative(0.15f, 0.3f, 0.22f, 0.63f, 0.22f, 0.97f)
                verticalLineToRelative(5.41f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-1.8f)
                arcToRelative(3f, 3f, 0f, false, true, -5.9f, 0f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(3f, 3f, 0f, false, true, -5.91f, -0.01f)
                arcTo(2.25f, 2.25f, 0f, false, true, 2f, 17.25f)
                verticalLineToRelative(-12f)
                close()
                moveTo(20.5f, 15.5f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(-0.32f, -4.5f)
                lineToRelative(-1.45f, -3.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.68f, -0.43f)
                horizontalLineTo(16.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.68f)
                close()
                moveTo(7f, 20.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(9.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
            }
        }.build()
        return _VehicleTruckProfile24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckProfile24: ImageVector? = null
