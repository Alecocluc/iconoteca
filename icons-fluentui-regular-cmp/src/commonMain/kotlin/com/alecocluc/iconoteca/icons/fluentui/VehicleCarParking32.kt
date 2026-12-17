package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCarParking32: ImageVector
    get() {
        if (_VehicleCarParking32 != null) {
            return _VehicleCarParking32!!
        }
        _VehicleCarParking32 = ImageVector.Builder(
            name = "VehicleCarParking32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(19f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(-1.5f, 0f)
                horizontalLineTo(10.4f)
                arcToRelative(4f, 4f, 0f, false, false, -3.9f, 3.13f)
                lineTo(5.86f, 9f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(0.42f)
                lineToRelative(-0.33f, 1.48f)
                arcTo(4f, 4f, 0f, false, false, 3f, 16f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 2.5f, 2.96f)
                verticalLineToRelative(-2.1f)
                arcTo(1f, 1f, 0f, false, true, 24f, 26f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(17.5f)
                verticalLineToRelative(-1.54f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -1.3f, -0.46f)
                horizontalLineTo(7.25f)
                lineToRelative(1.2f, -5.43f)
                arcTo(2f, 2f, 0f, false, true, 10.41f, 5f)
                horizontalLineTo(21.5f)
                verticalLineTo(3f)
                close()
                moveTo(5f, 26f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(7.5f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(-3f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(24f, 17.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _VehicleCarParking32!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarParking32: ImageVector? = null
