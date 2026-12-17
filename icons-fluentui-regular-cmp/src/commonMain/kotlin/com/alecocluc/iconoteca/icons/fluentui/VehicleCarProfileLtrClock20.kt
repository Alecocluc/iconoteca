package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCarProfileLtrClock20: ImageVector
    get() {
        if (_VehicleCarProfileLtrClock20 != null) {
            return _VehicleCarProfileLtrClock20!!
        }
        _VehicleCarProfileLtrClock20 = ImageVector.Builder(
            name = "VehicleCarProfileLtrClock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(3f, 12.56f)
                curveToRelative(0f, -0.71f, 0.3f, -1.37f, 0.8f, -1.83f)
                arcTo(5.5f, 5.5f, 0f, false, false, 10f, 8.66f)
                verticalLineTo(10f)
                horizontalLineToRelative(3.87f)
                lineToRelative(-1.24f, -2.23f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.3f, -0.77f)
                horizontalLineToRelative(-0.54f)
                curveToRelative(0.1f, -0.32f, 0.16f, -0.66f, 0.19f, -1f)
                horizontalLineToRelative(0.34f)
                curveToRelative(0.91f, 0f, 1.75f, 0.5f, 2.19f, 1.29f)
                lineToRelative(1.54f, 2.77f)
                lineToRelative(2.1f, 0.56f)
                arcTo(2.5f, 2.5f, 0f, false, true, 19f, 13.04f)
                verticalLineToRelative(1.21f)
                curveToRelative(0f, 0.7f, -0.42f, 1.32f, -1.02f, 1.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.93f, 0.15f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.93f, -0.16f)
                arcTo(1.75f, 1.75f, 0f, false, true, 3f, 14.25f)
                verticalLineToRelative(-1.69f)
                close()
                moveTo(5.53f, 11f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.4f, 0.1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4f, 12.56f)
                verticalLineToRelative(1.7f)
                curveToRelative(0f, 0.15f, 0.05f, 0.3f, 0.14f, 0.42f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.81f, 0.32f)
                horizontalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.81f, -0.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.14f, -0.43f)
                verticalLineToRelative(-1.21f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.11f, -1.45f)
                lineToRelative(-2.2f, -0.59f)
                horizontalLineTo(5.52f)
                close()
                moveToRelative(0.97f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtrClock20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtrClock20: ImageVector? = null
