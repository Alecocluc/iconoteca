package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTruckCheckmark16: ImageVector
    get() {
        if (_VehicleTruckCheckmark16 != null) {
            return _VehicleTruckCheckmark16!!
        }
        _VehicleTruckCheckmark16 = ImageVector.Builder(
            name = "VehicleTruckCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(3.85f, 6.35f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(3.5f, 5.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
                moveTo(4.5f, 10f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.9f, -8f)
                curveToRelative(0.9f, 0.08f, 1.6f, 0.84f, 1.6f, 1.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.38f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                lineToRelative(1.12f, 2.24f)
                curveToRelative(0.1f, 0.2f, 0.16f, 0.43f, 0.16f, 0.67f)
                verticalLineTo(11f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-0.56f)
                arcToRelative(2f, 2f, 0f, false, true, -3.88f, 0f)
                horizontalLineTo(6.94f)
                arcToRelative(2f, 2f, 0f, false, true, -3.91f, -0.15f)
                arcTo(1.75f, 1.75f, 0f, false, true, 2f, 10.75f)
                verticalLineTo(9.4f)
                curveToRelative(0.75f, 0.38f, 1.6f, 0.6f, 2.5f, 0.6f)
                close()
                moveTo(11f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.7f)
                lineToRelative(-0.87f, -1.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, -0.28f)
                horizontalLineTo(11f)
                close()
                moveToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(4f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
            }
        }.build()
        return _VehicleTruckCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckCheckmark16: ImageVector? = null
