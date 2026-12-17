package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleBicycle24: ImageVector
    get() {
        if (_VehicleBicycle24 != null) {
            return _VehicleBicycle24!!
        }
        _VehicleBicycle24 = ImageVector.Builder(
            name = "VehicleBicycle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.19f)
                lineToRelative(0.62f, 3f)
                horizontalLineTo(9f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.86f)
                lineToRelative(-0.9f, 3.16f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 4.9f, 4.35f)
                lineToRelative(4.47f, -5.21f)
                lineToRelative(0.25f, 1.2f)
                arcTo(4.5f, 4.5f, 0f, true, false, 17.7f, 11f)
                lineToRelative(-1.71f, -8.2f)
                arcTo(1f, 1f, 0f, false, false, 15f, 2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3.14f, 11.4f)
                lineToRelative(0.38f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.96f, -0.4f)
                lineToRelative(-0.36f, -1.72f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1.98f, 0.32f)
                close()
                moveToRelative(-5.83f, -0.3f)
                arcToRelative(4.52f, 4.52f, 0f, false, false, -2.21f, -1.8f)
                lineTo(8.75f, 9f)
                horizontalLineToRelative(5.08f)
                lineToRelative(-3.52f, 4.1f)
                close()
                moveToRelative(-2.76f, 0.13f)
                curveToRelative(0.37f, 0.17f, 0.7f, 0.44f, 0.95f, 0.77f)
                horizontalLineTo(7.33f)
                lineToRelative(0.22f, -0.77f)
                close()
                moveToRelative(-2.08f, 0f)
                lineToRelative(-0.43f, 1.5f)
                arcTo(1f, 1f, 0f, false, false, 6f, 16f)
                horizontalLineToRelative(2.95f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -3.48f, -2.78f)
                close()
            }
        }.build()
        return _VehicleBicycle24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBicycle24: ImageVector? = null
