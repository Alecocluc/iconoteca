package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleBicycle20: ImageVector
    get() {
        if (_VehicleBicycle20 != null) {
            return _VehicleBicycle20!!
        }
        _VehicleBicycle20 = ImageVector.Builder(
            name = "VehicleBicycle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.13f)
                lineToRelative(0.36f, 2f)
                horizontalLineTo(7.25f)
                verticalLineToRelative(-0.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6.5f, 4f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(0.7f)
                lineTo(5.4f, 9.02f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 4.06f, 3.2f)
                lineToRelative(3.23f, -4.3f)
                lineToRelative(0.24f, 1.32f)
                arcTo(3.75f, 3.75f, 0f, true, false, 14.41f, 9f)
                lineToRelative(-1.17f, -6.39f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-1.75f)
                close()
                moveToRelative(-3.6f, 5.13f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7.2f, 7f)
                horizontalLineToRelative(4.29f)
                lineToRelative(-2.69f, 3.58f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, -1.92f, -1.4f)
                lineToRelative(0.26f, -2.05f)
                close()
                moveTo(3.5f, 12.75f)
                curveToRelative(0f, -1.05f, 0.73f, -1.94f, 1.7f, -2.18f)
                lineTo(5f, 12.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, 0.84f)
                horizontalLineToRelative(2.24f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.49f, -0.25f)
                close()
                moveToRelative(3.1f, -1.25f)
                lineToRelative(0.1f, -0.8f)
                curveToRelative(0.37f, 0.18f, 0.7f, 0.46f, 0.92f, 0.8f)
                horizontalLineTo(6.6f)
                close()
                moveToRelative(6.61f, -0.75f)
                lineToRelative(0.3f, 1.64f)
                arcTo(0.75f, 0.75f, 0f, false, false, 15f, 12.1f)
                lineToRelative(-0.3f, -1.57f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -1.48f, 0.21f)
                close()
            }
        }.build()
        return _VehicleBicycle20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBicycle20: ImageVector? = null
