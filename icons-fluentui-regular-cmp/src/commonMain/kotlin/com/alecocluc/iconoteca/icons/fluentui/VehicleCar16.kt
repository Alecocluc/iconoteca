package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCar16: ImageVector
    get() {
        if (_VehicleCar16 != null) {
            return _VehicleCar16!!
        }
        _VehicleCar16 = ImageVector.Builder(
            name = "VehicleCar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 9f)
                close()
                moveToRelative(4.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(3.03f, 6.07f)
                lineTo(3.04f, 6f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.67f)
                lineToRelative(0.17f, -1.26f)
                arcTo(2f, 2f, 0f, false, true, 5.32f, 2f)
                horizontalLineToRelative(5.36f)
                arcToRelative(2f, 2f, 0f, false, true, 1.98f, 1.75f)
                lineTo(12.82f, 5f)
                horizontalLineToRelative(0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.55f)
                lineToRelative(0.01f, 0.07f)
                curveToRelative(0.6f, 0.2f, 1.04f, 0.76f, 1.04f, 1.43f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(12f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.67f, 0.43f, -1.23f, 1.03f, -1.43f)
                close()
                moveToRelative(1.3f, -2.2f)
                lineTo(4.05f, 6f)
                horizontalLineToRelative(7.9f)
                lineToRelative(-0.28f, -2.13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -0.87f)
                horizontalLineTo(5.33f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.87f)
                close()
                moveTo(12.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _VehicleCar16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCar16: ImageVector? = null
