package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTruckCheckmark28: ImageVector
    get() {
        if (_VehicleTruckCheckmark28 != null) {
            return _VehicleTruckCheckmark28!!
        }
        _VehicleTruckCheckmark28 = ImageVector.Builder(
            name = "VehicleTruckCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-7.65f, 2.85f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(6f, 9.29f)
                lineTo(4.35f, 7.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
                moveTo(7.5f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 6f, -12f)
                horizontalLineToRelative(2.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19f, 5.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.24f)
                curveToRelative(1.06f, 0f, 2.02f, 0.6f, 2.48f, 1.56f)
                lineToRelative(2.01f, 4.2f)
                curveToRelative(0.18f, 0.38f, 0.27f, 0.78f, 0.27f, 1.2f)
                verticalLineToRelative(6.29f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23.25f, 23f)
                horizontalLineToRelative(-2.29f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -6.92f, 0f)
                horizontalLineToRelative(-2.08f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -6.92f, 0f)
                horizontalLineToRelative(-0.29f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 20.25f)
                verticalLineTo(12.6f)
                arcTo(7.48f, 7.48f, 0f, false, false, 7.5f, 15f)
                close()
                moveToRelative(8.06f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 3.88f, -1f)
                arcToRelative(2f, 2f, 0f, false, false, -3.88f, 1f)
                close()
                moveTo(8.5f, 24.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(16f, -6.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.75f)
                verticalLineTo(18f)
                close()
                moveTo(19f, 13f)
                horizontalLineToRelative(5.18f)
                lineToRelative(-1.81f, -3.79f)
                curveToRelative(-0.21f, -0.43f, -0.65f, -0.71f, -1.13f, -0.71f)
                horizontalLineTo(19f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _VehicleTruckCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckCheckmark28: ImageVector? = null
