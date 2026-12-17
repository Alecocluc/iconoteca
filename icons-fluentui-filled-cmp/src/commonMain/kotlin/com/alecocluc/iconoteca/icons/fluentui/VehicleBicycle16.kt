package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleBicycle16: ImageVector
    get() {
        if (_VehicleBicycle16 != null) {
            return _VehicleBicycle16!!
        }
        _VehicleBicycle16 = ImageVector.Builder(
            name = "VehicleBicycle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.9f)
                lineToRelative(0.34f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 5.25f, 3f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(0.68f)
                lineTo(4.13f, 7f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 3.08f, 1.92f)
                lineToRelative(3.22f, -2.48f)
                lineToRelative(0.17f, 0.77f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 1.5f, -0.2f)
                lineToRelative(-1.12f, -4.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.73f, -0.58f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(5.61f, 7.3f)
                lineTo(5.86f, 6f)
                horizontalLineToRelative(2.68f)
                lineTo(6.3f, 7.73f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -0.7f, -0.43f)
                close()
                moveTo(2.5f, 10.25f)
                curveToRelative(0f, -0.82f, 0.56f, -1.5f, 1.32f, -1.7f)
                lineToRelative(-0.3f, 1.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.19f, 0.74f)
                lineToRelative(1.25f, -0.96f)
                arcTo(1.76f, 1.76f, 0f, false, true, 4.25f, 12f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
                moveToRelative(8.44f, -1.55f)
                lineToRelative(0.33f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.46f, -0.34f)
                lineToRelative(-0.27f, -1.18f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -1.52f, 0.05f)
                close()
            }
        }.build()
        return _VehicleBicycle16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBicycle16: ImageVector? = null
