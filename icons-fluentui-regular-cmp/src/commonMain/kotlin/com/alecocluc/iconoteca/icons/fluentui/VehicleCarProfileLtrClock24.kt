package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCarProfileLtrClock24: ImageVector
    get() {
        if (_VehicleCarProfileLtrClock24 != null) {
            return _VehicleCarProfileLtrClock24!!
        }
        _VehicleCarProfileLtrClock24 = ImageVector.Builder(
            name = "VehicleCarProfileLtrClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(6.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(6.33f, 5f)
                curveToRelative(0.11f, -0.48f, 0.17f, -0.98f, 0.17f, -1.5f)
                curveToRelative(0.92f, 0.05f, 1.76f, 0.55f, 2.23f, 1.35f)
                lineToRelative(2.5f, 4.25f)
                lineToRelative(2.19f, 0.54f)
                curveToRelative(1.22f, 0.31f, 2.08f, 1.41f, 2.08f, 2.67f)
                verticalLineTo(17f)
                curveToRelative(0f, 1.1f, -0.65f, 2.05f, -1.59f, 2.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.25f, 0.25f)
                horizontalLineTo(9.34f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.32f, -0.61f)
                arcTo(2.74f, 2.74f, 0f, false, true, 2f, 17f)
                verticalLineToRelative(-2.25f)
                curveToRelative(0f, -1.08f, 0.62f, -2.02f, 1.53f, -2.47f)
                arcTo(6.47f, 6.47f, 0f, false, false, 11f, 11.2f)
                verticalLineTo(12f)
                horizontalLineToRelative(4.93f)
                lineToRelative(-2f, -3.39f)
                arcTo(1.25f, 1.25f, 0f, false, false, 12.86f, 8f)
                horizontalLineToRelative(-0.03f)
                close()
                moveToRelative(1.2f, 10.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 6.28f, -0.6f)
                curveToRelative(0.12f, -0.18f, 0.19f, -0.4f, 0.19f, -0.65f)
                verticalLineToRelative(-1.69f)
                curveToRelative(0f, -0.57f, -0.39f, -1.07f, -0.95f, -1.21f)
                lineToRelative(-2.4f, -0.6f)
                horizontalLineTo(4.76f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.27f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.96f, 1.23f)
                horizontalLineToRelative(4.58f)
                close()
                moveTo(6.26f, 17f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveToRelative(9.25f, 1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.5f, 0f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtrClock24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtrClock24: ImageVector? = null
