package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleMotorcycle16: ImageVector
    get() {
        if (_VehicleMotorcycle16 != null) {
            return _VehicleMotorcycle16!!
        }
        _VehicleMotorcycle16 = ImageVector.Builder(
            name = "VehicleMotorcycle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.11f)
                curveToRelative(0.59f, 0f, 1.12f, 0.34f, 1.36f, 0.87f)
                lineToRelative(0.34f, 0.72f)
                curveToRelative(0.27f, -0.36f, 0.7f, -0.59f, 1.19f, -0.59f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1.07f)
                lineToRelative(0.5f, 1.07f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -3.99f, -2.01f)
                lineToRelative(-0.34f, -0.75f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 9f)
                horizontalLineToRelative(-3f)
                curveToRelative(0.22f, 0.3f, 0.38f, 0.63f, 0.45f, 1f)
                horizontalLineToRelative(2.81f)
                curveToRelative(-0.46f, 0.62f, -1.2f, 1f, -2f, 1f)
                horizontalLineToRelative(-0.81f)
                arcTo(2.5f, 2.5f, 0f, true, true, 3.5f, 8f)
                horizontalLineToRelative(2.2f)
                lineToRelative(0.3f, -0.62f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.24f, 6f)
                horizontalLineToRelative(1.62f)
                lineToRelative(-0.8f, -1.71f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8.62f, 4f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(5.05f, 7.21f)
                lineToRelative(-0.6f, -1.28f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -0.14f, -3f)
                lineToRelative(0.6f, 1.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, 0.42f)
                close()
                moveTo(3.5f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(11f, 5.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _VehicleMotorcycle16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleMotorcycle16: ImageVector? = null
