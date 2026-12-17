package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleBicycle24: ImageVector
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
                moveTo(12.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.43f)
                lineToRelative(0.95f, 3.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(5.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7.75f, 5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.19f)
                lineToRelative(-0.3f, 1.81f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 4.3f, 4.06f)
                lineToRelative(4.65f, -4.65f)
                lineToRelative(0.28f, 1f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 1.44f, -0.4f)
                lineToRelative(-1.9f, -6.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.72f, -0.55f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3.58f, 9.4f)
                lineToRelative(0.7f, 2.55f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.44f, -0.4f)
                lineToRelative(-0.7f, -2.55f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -1.44f, 0.4f)
                close()
                moveToRelative(-5.77f, 0.47f)
                arcToRelative(4.26f, 4.26f, 0f, false, false, -2.38f, -2.12f)
                lineToRelative(0.2f, -1.25f)
                horizontalLineToRelative(5.56f)
                lineToRelative(-3.38f, 3.37f)
                close()
                moveToRelative(-2.64f, -0.6f)
                curveToRelative(0.72f, 0.33f, 1.26f, 0.96f, 1.48f, 1.73f)
                horizontalLineTo(7.64f)
                lineToRelative(0.28f, -1.74f)
                close()
                moveToRelative(-1.47f, -0.25f)
                lineTo(6f, 14.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.74f, 0.88f)
                horizontalLineTo(9.4f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -2.95f, -3.48f)
                close()
            }
        }.build()
        return _VehicleBicycle24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBicycle24: ImageVector? = null
