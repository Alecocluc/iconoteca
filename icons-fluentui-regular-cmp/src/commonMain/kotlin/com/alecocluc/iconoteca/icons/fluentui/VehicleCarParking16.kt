package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCarParking16: ImageVector
    get() {
        if (_VehicleCarParking16 != null) {
            return _VehicleCarParking16!!
        }
        _VehicleCarParking16 = ImageVector.Builder(
            name = "VehicleCarParking16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(5.32f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.32f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.87f)
                lineTo(4.06f, 6f)
                horizontalLineTo(9.1f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(12f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.67f, 0.43f, -1.23f, 1.03f, -1.43f)
                lineTo(3.04f, 6f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.67f)
                lineToRelative(0.17f, -1.26f)
                arcTo(2f, 2f, 0f, false, true, 5.32f, 2f)
                close()
                moveToRelative(5.43f, 6.25f)
                curveToRelative(0.09f, 0f, 0.17f, 0.02f, 0.25f, 0.04f)
                verticalLineToRelative(1.42f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.25f, -1.46f)
                close()
                moveTo(6f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 9f)
                close()
            }
        }.build()
        return _VehicleCarParking16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarParking16: ImageVector? = null
