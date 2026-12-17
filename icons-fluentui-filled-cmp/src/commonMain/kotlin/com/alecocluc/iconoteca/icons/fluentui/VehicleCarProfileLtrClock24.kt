package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCarProfileLtrClock24: ImageVector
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
                moveToRelative(4.5f, 8.19f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -7.47f, 1.1f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 14.74f)
                verticalLineTo(17f)
                curveToRelative(0f, 0.86f, 0.4f, 1.64f, 1.02f, 2.14f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.32f, 0.61f)
                horizontalLineToRelative(4.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.25f, -0.26f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 17f)
                verticalLineToRelative(-1.69f)
                curveToRelative(0f, -1.26f, -0.86f, -2.36f, -2.08f, -2.67f)
                lineToRelative(-2.19f, -0.54f)
                lineToRelative(-2.5f, -4.25f)
                curveToRelative(-0.47f, -0.8f, -1.31f, -1.3f, -2.23f, -1.35f)
                curveToRelative(0f, 0.52f, -0.06f, 1.02f, -0.17f, 1.5f)
                horizontalLineToRelative(0.03f)
                curveToRelative(0.44f, 0f, 0.85f, 0.23f, 1.07f, 0.61f)
                lineToRelative(2f, 3.39f)
                horizontalLineTo(11f)
                verticalLineToRelative(-0.81f)
                close()
                moveToRelative(-6.5f, 7.56f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveToRelative(12.75f, 1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, 3.5f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtrClock24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtrClock24: ImageVector? = null
