package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTractor24: ImageVector
    get() {
        if (_VehicleTractor24 != null) {
            return _VehicleTractor24!!
        }
        _VehicleTractor24 = ImageVector.Builder(
            name = "VehicleTractor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.02f, 3f)
                curveToRelative(-1.1f, 0f, -2.04f, 0.8f, -2.22f, 1.88f)
                lineToRelative(-0.82f, 4.93f)
                arcTo(6f, 6f, 0f, true, false, 12.66f, 17f)
                horizontalLineToRelative(3.38f)
                arcTo(3.5f, 3.5f, 0f, true, false, 22f, 15.05f)
                verticalLineToRelative(-2.8f)
                curveTo(22f, 10.45f, 20.54f, 9f, 18.75f, 9f)
                horizontalLineTo(17.5f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2.11f)
                lineToRelative(-0.7f, -4.12f)
                arcTo(2.25f, 2.25f, 0f, false, false, 10.99f, 3f)
                horizontalLineTo(7.02f)
                close()
                moveToRelative(5.96f, 12.5f)
                lineTo(13f, 15f)
                curveToRelative(0f, -1.8f, -0.79f, -3.4f, -2.03f, -4.5f)
                horizontalLineToRelative(7.78f)
                curveToRelative(0.96f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.87f, 1.35f)
                horizontalLineToRelative(-3.65f)
                close()
                moveTo(7.04f, 9f)
                arcToRelative(6.34f, 6.34f, 0f, false, false, -1.43f, 0.16f)
                lineToRelative(0.67f, -4.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.74f, -0.63f)
                horizontalLineToRelative(3.96f)
                curveToRelative(0.37f, 0f, 0.68f, 0.27f, 0.74f, 0.63f)
                lineTo(12.36f, 9f)
                horizontalLineTo(7.04f)
                close()
                moveToRelative(12.46f, 6.5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(-17f, -0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
            }
        }.build()
        return _VehicleTractor24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTractor24: ImageVector? = null
