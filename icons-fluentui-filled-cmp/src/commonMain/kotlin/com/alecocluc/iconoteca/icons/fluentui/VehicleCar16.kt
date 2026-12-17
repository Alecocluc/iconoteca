package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCar16: ImageVector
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
                moveTo(3.04f, 6f)
                verticalLineToRelative(0.07f)
                curveTo(2.43f, 6.27f, 2f, 6.83f, 2f, 7.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.04f, -1.43f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.68f)
                lineToRelative(-0.16f, -1.25f)
                arcTo(2f, 2f, 0f, false, false, 10.68f, 2f)
                horizontalLineTo(5.32f)
                arcToRelative(2f, 2f, 0f, false, false, -1.98f, 1.74f)
                lineTo(3.17f, 5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.54f)
                close()
                moveToRelative(2.28f, -3f)
                horizontalLineToRelative(5.36f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.87f)
                lineTo(11.93f, 6f)
                horizontalLineTo(4.05f)
                lineToRelative(0.28f, -2.13f)
                arcTo(1f, 1f, 0f, false, true, 5.32f, 3f)
                close()
                moveToRelative(-0.07f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(12.5f, 13f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13f)
                close()
                moveTo(5f, 13f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _VehicleCar16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCar16: ImageVector? = null
