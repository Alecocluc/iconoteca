package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleCarProfileLtr16: ImageVector
    get() {
        if (_VehicleCarProfileLtr16 != null) {
            return _VehicleCarProfileLtr16!!
        }
        _VehicleCarProfileLtr16 = ImageVector.Builder(
            name = "VehicleCarProfileLtr16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.78f, 6.5f)
                lineToRelative(-0.14f, -0.05f)
                lineToRelative(-1.13f, -2.13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.3f, 3f)
                horizontalLineTo(5.44f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.37f, 1.7f)
                lineToRelative(-0.54f, 1.63f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 8.63f)
                verticalLineToRelative(1.12f)
                curveToRelative(0f, 0.71f, 0.42f, 1.32f, 1.03f, 1.6f)
                arcToRelative(2f, 2f, 0f, false, false, 3.9f, 0.15f)
                horizontalLineToRelative(4.13f)
                arcToRelative(2f, 2f, 0f, false, false, 3.91f, -0.15f)
                curveToRelative(0.6f, -0.28f, 1.03f, -0.89f, 1.03f, -1.6f)
                verticalLineToRelative(-0.34f)
                curveToRelative(0f, -1.06f, -0.67f, -2f, -1.66f, -2.35f)
                lineToRelative(-1.51f, -0.54f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-0.05f)
                close()
                moveTo(5.44f, 4f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(3.53f)
                lineToRelative(0.49f, -1.47f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.44f, 4f)
                close()
                moveTo(7.5f, 4f)
                horizontalLineToRelative(0.8f)
                curveToRelative(0.55f, 0f, 1.06f, 0.3f, 1.32f, 0.8f)
                lineToRelative(0.91f, 1.7f)
                horizontalLineTo(7.5f)
                verticalLineTo(4f)
                close()
                moveToRelative(4.1f, 3.5f)
                lineTo(13f, 8f)
                curveToRelative(0.6f, 0.21f, 1f, 0.78f, 1f, 1.41f)
                verticalLineToRelative(0.34f)
                curveToRelative(0f, 0.18f, -0.06f, 0.34f, -0.16f, 0.46f)
                arcToRelative(2f, 2f, 0f, false, false, -3.78f, 0.29f)
                horizontalLineTo(5.94f)
                arcToRelative(2f, 2f, 0f, false, false, -3.78f, -0.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.16f, -0.46f)
                verticalLineTo(8.64f)
                curveToRelative(0f, -0.45f, 0.2f, -0.86f, 0.52f, -1.14f)
                horizontalLineToRelative(9.08f)
                close()
                moveTo(3f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(9f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _VehicleCarProfileLtr16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileLtr16: ImageVector? = null
