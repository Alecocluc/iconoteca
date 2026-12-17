package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCar32: ImageVector
    get() {
        if (_VehicleCar32 != null) {
            return _VehicleCar32!!
        }
        _VehicleCar32 = ImageVector.Builder(
            name = "VehicleCar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 6.13f)
                arcTo(4f, 4f, 0f, false, true, 10.4f, 3f)
                horizontalLineToRelative(11.2f)
                arcToRelative(4f, 4f, 0f, false, true, 3.9f, 3.13f)
                lineTo(26.14f, 9f)
                horizontalLineTo(27f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.42f)
                lineToRelative(0.33f, 1.48f)
                arcTo(4f, 4f, 0f, false, true, 29f, 16f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 2.09f, -3.52f)
                lineTo(5.42f, 11f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.86f)
                lineToRelative(0.64f, -2.87f)
                close()
                moveToRelative(17.05f, 0.44f)
                arcTo(2f, 2f, 0f, false, false, 21.59f, 5f)
                horizontalLineTo(10.41f)
                arcToRelative(2f, 2f, 0f, false, false, -1.96f, 1.57f)
                lineTo(7.25f, 12f)
                horizontalLineToRelative(17.5f)
                lineToRelative(-1.2f, -5.43f)
                close()
                moveTo(24f, 25f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(5f, 25f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(2f, -11f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(-7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(6.5f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(11f, 17.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(22.5f, 19f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _VehicleCar32!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCar32: ImageVector? = null
