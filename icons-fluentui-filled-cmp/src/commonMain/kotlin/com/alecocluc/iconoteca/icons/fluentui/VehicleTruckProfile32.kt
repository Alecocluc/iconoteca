package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTruckProfile32: ImageVector
    get() {
        if (_VehicleTruckProfile32 != null) {
            return _VehicleTruckProfile32!!
        }
        _VehicleTruckProfile32 = ImageVector.Builder(
            name = "VehicleTruckProfile32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(13.5f)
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
                verticalLineTo(6.25f)
                close()
                moveTo(18.27f, 26f)
                arcToRelative(2f, 2f, 0f, true, false, 3.46f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -3.46f, 2f)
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
                moveToRelative(4f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _VehicleTruckProfile32!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckProfile32: ImageVector? = null
