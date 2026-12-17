package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCarProfileLtr20: ImageVector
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
                moveTo(5.52f, 6.03f)
                lineTo(4.86f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(5f)
                horizontalLineTo(6.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.42f, 1.03f)
                close()
                moveTo(4.52f, 9f)
                lineToRelative(-0.26f, 0.08f)
                lineToRelative(-0.12f, 0.03f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3f, 10.56f)
                verticalLineToRelative(1.69f)
                curveToRelative(0f, 0.16f, 0.05f, 0.31f, 0.14f, 0.43f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.81f, 0.32f)
                horizontalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.81f, -0.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.14f, -0.43f)
                verticalLineToRelative(-1.21f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.11f, -1.45f)
                lineTo(13.69f, 9f)
                horizontalLineTo(4.52f)
                close()
                moveToRelative(8.35f, -1f)
                lineToRelative(-1.24f, -2.23f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.3f, -0.77f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3.87f)
                close()
                moveTo(18f, 12.25f)
                curveToRelative(0f, 0.7f, -0.42f, 1.32f, -1.02f, 1.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.93f, 0.15f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.93f, -0.16f)
                arcTo(1.75f, 1.75f, 0f, false, true, 2f, 12.25f)
                verticalLineToRelative(-1.69f)
                curveToRelative(0f, -1.1f, 0.71f, -2.06f, 1.75f, -2.38f)
                lineToRelative(0.82f, -2.47f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.94f, 4f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.91f, 0f, 1.75f, 0.5f, 2.19f, 1.29f)
                lineToRelative(1.54f, 2.77f)
                lineToRelative(2.1f, 0.56f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 11.04f)
                verticalLineToRelative(1.21f)
                close()
                moveTo(5.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtr20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtr20: ImageVector? = null
