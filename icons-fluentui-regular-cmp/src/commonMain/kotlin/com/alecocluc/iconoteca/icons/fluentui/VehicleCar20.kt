package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCar20: ImageVector
    get() {
        if (_VehicleCar20 != null) {
            return _VehicleCar20!!
        }
        _VehicleCar20 = ImageVector.Builder(
            name = "VehicleCar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.86f, 3f)
                curveToRelative(1.2f, 0f, 2.22f, 0.84f, 2.45f, 2.01f)
                lineToRelative(0.2f, 0.99f)
                horizontalLineToRelative(0.74f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-0.44f)
                lineToRelative(0.11f, 0.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 18f, 9.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.68f, 0.46f, -1.26f, 1.08f, -1.44f)
                lineToRelative(0.11f, -0.56f)
                horizontalLineToRelative(-0.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.74f)
                lineToRelative(0.2f, -0.99f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.14f, 3f)
                horizontalLineToRelative(7.72f)
                close()
                moveToRelative(2.64f, 6f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(6f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(-0.14f, -7f)
                horizontalLineTo(6.14f)
                curveToRelative(-0.72f, 0f, -1.33f, 0.5f, -1.47f, 1.2f)
                lineTo(4.1f, 8f)
                horizontalLineToRelative(11.78f)
                lineToRelative(-0.56f, -2.8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.86f, 4f)
                close()
            }
        }.build()
        return _VehicleCar20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCar20: ImageVector? = null
