package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTruckCheckmark32: ImageVector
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
                moveTo(2f, 14.66f)
                curveToRelative(0.57f, 0.7f, 1.24f, 1.32f, 2f, 1.82f)
                verticalLineToRelative(6.27f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(0.88f)
                arcToRelative(4f, 4f, 0f, false, true, 7.74f, 0f)
                horizontalLineToRelative(2.26f)
                arcTo(4f, 4f, 0f, false, true, 20f, 21f)
                verticalLineTo(6.25f)
                curveTo(20f, 5.56f, 19.44f, 5f, 18.75f, 5f)
                horizontalLineToRelative(-1.69f)
                arcToRelative(9.02f, 9.02f, 0f, false, false, -1.35f, -2f)
                horizontalLineToRelative(3.04f)
                curveTo(20.55f, 3f, 22f, 4.46f, 22f, 6.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.52f)
                curveToRelative(1.3f, 0f, 2.47f, 0.77f, 2.98f, 1.97f)
                lineToRelative(2.24f, 5.21f)
                curveToRelative(0.17f, 0.4f, 0.26f, 0.84f, 0.26f, 1.28f)
                verticalLineToRelative(7.29f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-2.88f)
                arcToRelative(4f, 4f, 0f, false, true, -7.74f, 0f)
                horizontalLineToRelative(-2.26f)
                arcToRelative(4f, 4f, 0f, false, true, -7.74f, 0f)
                horizontalLineToRelative(-0.88f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 22.75f)
                verticalLineToRelative(-8.1f)
                close()
                moveTo(23.87f, 24f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5.54f)
                arcTo(4f, 4f, 0f, false, true, 23.87f, 24f)
                close()
                moveToRelative(-5.6f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -2f)
                close()
                moveTo(10f, 27f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(12f, -13f)
                horizontalLineToRelative(5.48f)
                lineToRelative(-1.81f, -4.24f)
                curveToRelative(-0.2f, -0.46f, -0.65f, -0.76f, -1.15f, -0.76f)
                horizontalLineTo(22f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _VehicleTruckCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckCheckmark32: ImageVector? = null
