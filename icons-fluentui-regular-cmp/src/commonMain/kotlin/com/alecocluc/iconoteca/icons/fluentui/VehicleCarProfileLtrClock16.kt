package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCarProfileLtrClock16: ImageVector
    get() {
        if (_VehicleCarProfileLtrClock16 != null) {
            return _VehicleCarProfileLtrClock16!!
        }
        _VehicleCarProfileLtrClock16 = ImageVector.Builder(
            name = "VehicleCarProfileLtrClock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(4.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(8.1f, 6.5f)
                horizontalLineTo(8.28f)
                curveToRelative(0.31f, -0.3f, 0.6f, -0.63f, 0.83f, -1f)
                horizontalLineToRelative(2.42f)
                lineToRelative(-0.9f, -1.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.67f, -0.65f)
                arcTo(5.56f, 5.56f, 0f, false, false, 10f, 5.1f)
                curveToRelative(0.64f, 0.18f, 1.2f, 0.62f, 1.52f, 1.22f)
                lineToRelative(1.13f, 2.13f)
                lineToRelative(0.14f, 0.05f)
                horizontalLineToRelative(0.05f)
                verticalLineToRelative(0.02f)
                lineToRelative(1.5f, 0.54f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 11.4f)
                verticalLineToRelative(0.34f)
                curveToRelative(0f, 0.71f, -0.42f, 1.32f, -1.03f, 1.6f)
                arcToRelative(2f, 2f, 0f, false, true, -3.9f, 0.15f)
                horizontalLineTo(6.93f)
                arcToRelative(2f, 2f, 0f, false, true, -3.91f, -0.15f)
                arcTo(1.75f, 1.75f, 0f, false, true, 2f, 11.75f)
                verticalLineToRelative(-1.11f)
                lineToRelative(0.01f, -0.23f)
                curveToRelative(0.31f, 0.16f, 0.65f, 0.29f, 0.99f, 0.38f)
                verticalLineToRelative(0.96f)
                curveToRelative(0f, 0.18f, 0.06f, 0.34f, 0.16f, 0.46f)
                arcToRelative(2f, 2f, 0f, false, true, 3.78f, 0.29f)
                horizontalLineToRelative(4.12f)
                arcToRelative(2f, 2f, 0f, false, true, 3.78f, -0.29f)
                curveToRelative(0.1f, -0.12f, 0.16f, -0.28f, 0.16f, -0.46f)
                verticalLineToRelative(-0.34f)
                curveToRelative(0f, -0.63f, -0.4f, -1.2f, -1f, -1.41f)
                lineToRelative(-1.4f, -0.5f)
                close()
                moveTo(4f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(9f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtrClock16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtrClock16: ImageVector? = null
