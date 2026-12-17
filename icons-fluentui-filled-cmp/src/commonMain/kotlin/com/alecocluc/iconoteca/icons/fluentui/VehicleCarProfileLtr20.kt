package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCarProfileLtr20: ImageVector
    get() {
        if (_VehicleCarProfileLtr20 != null) {
            return _VehicleCarProfileLtr20!!
        }
        _VehicleCarProfileLtr20 = ImageVector.Builder(
            name = "VehicleCarProfileLtr20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.98f, 13.84f)
                curveToRelative(0.6f, -0.27f, 1.02f, -0.88f, 1.02f, -1.59f)
                verticalLineToRelative(-1.21f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.86f, -2.42f)
                lineToRelative(-2.09f, -0.56f)
                lineToRelative(-1.54f, -2.77f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.32f, 4f)
                horizontalLineTo(6.94f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.37f, 1.7f)
                lineToRelative(-0.82f, 2.48f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 10.56f)
                verticalLineToRelative(1.69f)
                curveToRelative(0f, 0.7f, 0.42f, 1.32f, 1.02f, 1.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.93f, 0.15f)
                horizontalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.93f, -0.16f)
                close()
                moveTo(6.94f, 5f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineTo(4.86f)
                lineToRelative(0.66f, -1.97f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.94f, 5f)
                close()
                moveToRelative(4.7f, 0.77f)
                lineTo(12.86f, 8f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.32f)
                curveToRelative(0.55f, 0f, 1.05f, 0.3f, 1.31f, 0.77f)
                close()
                moveTo(4f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtr20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtr20: ImageVector? = null
