package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCarProfileLtr24: ImageVector
    get() {
        if (_VehicleCarProfileLtr24 != null) {
            return _VehicleCarProfileLtr24!!
        }
        _VehicleCarProfileLtr24 = ImageVector.Builder(
            name = "VehicleCarProfileLtr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.03f, 4f)
                curveToRelative(-1.24f, 0f, -2.33f, 0.83f, -2.66f, 2.03f)
                lineToRelative(-0.95f, 3.49f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 12.25f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.86f, 0.4f, 1.64f, 1.02f, 2.14f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.32f, 0.61f)
                horizontalLineToRelative(4.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.25f, -0.26f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 14.5f)
                verticalLineToRelative(-1.69f)
                curveToRelative(0f, -1.26f, -0.86f, -2.36f, -2.08f, -2.67f)
                lineToRelative(-2.19f, -0.54f)
                lineToRelative(-2.5f, -4.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12.86f, 4f)
                horizontalLineTo(8.03f)
                close()
                moveToRelative(-1.2f, 2.42f)
                curveToRelative(0.14f, -0.54f, 0.63f, -0.92f, 1.2f, -0.92f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(4f)
                horizontalLineTo(5.98f)
                lineToRelative(0.84f, -3.08f)
                close()
                moveTo(11f, 9.5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1.86f)
                curveToRelative(0.44f, 0f, 0.85f, 0.23f, 1.07f, 0.61f)
                lineToRelative(2f, 3.39f)
                horizontalLineTo(11f)
                close()
                moveToRelative(-4.75f, 5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
                moveToRelative(9.25f, 1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtr24: ImageVector? = null
