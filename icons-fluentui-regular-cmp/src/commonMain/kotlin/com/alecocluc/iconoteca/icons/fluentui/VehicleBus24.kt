package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleBus24: ImageVector
    get() {
        if (_VehicleBus24 != null) {
            return _VehicleBus24!!
        }
        _VehicleBus24 = ImageVector.Builder(
            name = "VehicleBus24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(9f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(10.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(-3f, -3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 4f, 5.75f)
                verticalLineTo(9.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(8.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(20f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 16.25f, 2f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(18.5f, 18.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(0f, -1.5f)
                horizontalLineToRelative(-13f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-13f, 2.75f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                close()
                moveToRelative(0f, -14f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.75f)
                horizontalLineToRelative(-13f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _VehicleBus24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBus24: ImageVector? = null
