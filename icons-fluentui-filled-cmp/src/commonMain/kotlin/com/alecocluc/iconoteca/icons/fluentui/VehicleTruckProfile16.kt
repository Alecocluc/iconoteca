package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTruckProfile16: ImageVector
    get() {
        if (_VehicleTruckProfile16 != null) {
            return _VehicleTruckProfile16!!
        }
        _VehicleTruckProfile16 = ImageVector.Builder(
            name = "VehicleTruckProfile16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.75f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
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
                verticalLineToRelative(-7f)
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
        return _VehicleTruckProfile16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckProfile16: ImageVector? = null
