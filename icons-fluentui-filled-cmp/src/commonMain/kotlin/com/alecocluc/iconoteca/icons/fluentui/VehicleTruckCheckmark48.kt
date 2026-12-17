package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTruckCheckmark48: ImageVector
    get() {
        if (_VehicleTruckCheckmark48 != null) {
            return _VehicleTruckCheckmark48!!
        }
        _VehicleTruckCheckmark48 = ImageVector.Builder(
            name = "VehicleTruckCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-12.3f, 4.7f)
                lineToRelative(8f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(11f, 15.58f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                close()
                moveTo(13f, 26f)
                arcTo(13f, 13f, 0f, false, false, 23.96f, 6f)
                horizontalLineToRelative(4.79f)
                curveTo(31.1f, 6f, 33f, 7.9f, 33f, 10.25f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.31f)
                curveToRelative(1.67f, 0f, 3.19f, 0.98f, 3.88f, 2.5f)
                lineToRelative(3.44f, 7.65f)
                curveToRelative(0.24f, 0.55f, 0.37f, 1.14f, 0.37f, 1.74f)
                verticalLineToRelative(10.86f)
                curveTo(44f, 37.1f, 42.1f, 39f, 39.75f, 39f)
                horizontalLineToRelative(-3.83f)
                arcToRelative(6f, 6f, 0f, false, true, -11.84f, 0f)
                horizontalLineToRelative(-4.16f)
                arcToRelative(6f, 6f, 0f, false, true, -11.84f, 0f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 34.75f)
                verticalLineTo(22.38f)
                arcTo(12.96f, 12.96f, 0f, false, false, 13f, 26f)
                close()
                moveToRelative(13.64f, 13f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 6.72f, -2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -6.72f, 2f)
                close()
                moveTo(14f, 41.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveTo(41.5f, 31f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.25f)
                verticalLineTo(31f)
                close()
                moveTo(33f, 22f)
                horizontalLineToRelative(7.82f)
                lineToRelative(-2.91f, -6.47f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.6f, -1.03f)
                horizontalLineTo(33f)
                verticalLineTo(22f)
                close()
            }
        }.build()
        return _VehicleTruckCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckCheckmark48: ImageVector? = null
