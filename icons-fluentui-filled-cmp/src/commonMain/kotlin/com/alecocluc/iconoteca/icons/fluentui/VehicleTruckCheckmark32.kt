package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTruckCheckmark32: ImageVector
    get() {
        if (_VehicleTruckCheckmark32 != null) {
            return _VehicleTruckCheckmark32!!
        }
        _VehicleTruckCheckmark32 = ImageVector.Builder(
            name = "VehicleTruckCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-0.72f, 11.03f)
                lineToRelative(5.25f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                close()
                moveTo(18f, 9f)
                arcToRelative(9f, 9f, 0f, false, true, -16f, 5.66f)
                verticalLineToRelative(8.09f)
                curveTo(2f, 24.55f, 3.46f, 26f, 5.25f, 26f)
                horizontalLineToRelative(0.88f)
                arcToRelative(4f, 4f, 0f, false, false, 7.74f, 0f)
                horizontalLineToRelative(2.26f)
                arcToRelative(4f, 4f, 0f, false, false, 7.74f, 0f)
                horizontalLineToRelative(2.88f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.29f)
                curveToRelative(0f, -0.44f, -0.09f, -0.87f, -0.26f, -1.28f)
                lineTo(27.5f, 8.97f)
                arcTo(3.25f, 3.25f, 0f, false, false, 24.52f, 7f)
                horizontalLineTo(22f)
                verticalLineToRelative(-0.75f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineToRelative(-3.04f)
                arcTo(8.97f, 8.97f, 0f, false, true, 18f, 9f)
                close()
                moveToRelative(0.27f, 17f)
                arcToRelative(2f, 2f, 0f, true, true, 3.46f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, -3.46f, 2f)
                close()
                moveTo(10f, 27f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(12f, -13f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.52f)
                curveToRelative(0.5f, 0f, 0.95f, 0.3f, 1.15f, 0.76f)
                lineTo(27.48f, 14f)
                horizontalLineTo(22f)
                close()
                moveToRelative(4f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
            }
        }.build()
        return _VehicleTruckCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckCheckmark32: ImageVector? = null
