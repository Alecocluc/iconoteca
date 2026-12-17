package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleBicycle20: ImageVector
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
                moveTo(10.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.59f)
                lineToRelative(0.6f, 3f)
                horizontalLineTo(7f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.46f)
                lineTo(5.58f, 9f)
                horizontalLineTo(5.5f)
                arcTo(3.5f, 3.5f, 0f, true, false, 9f, 12.67f)
                lineToRelative(3.97f, -5.3f)
                lineToRelative(0.36f, 1.83f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0.98f, -0.2f)
                lineTo(13f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, -0.4f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(3f, 12.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.41f, 10f)
                lineToRelative(-0.4f, 2.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.49f, 0.58f)
                horizontalLineToRelative(2.45f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 12.5f)
                close()
                moveToRelative(3.09f, -0.5f)
                lineToRelative(0.3f, -1.83f)
                curveToRelative(0.8f, 0.3f, 1.39f, 0.99f, 1.56f, 1.83f)
                horizontalLineTo(6.09f)
                close()
                moveToRelative(0.47f, -2.84f)
                lineTo(6.92f, 7f)
                horizontalLineTo(12f)
                lineToRelative(-3.22f, 4.29f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.22f, -2.13f)
                close()
                moveToRelative(6.97f, 1.04f)
                lineToRelative(0.48f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, -0.2f)
                lineToRelative(-0.48f, -2.4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.98f, 0.2f)
                close()
            }
        }.build()
        return _VehicleBicycle20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBicycle20: ImageVector? = null
