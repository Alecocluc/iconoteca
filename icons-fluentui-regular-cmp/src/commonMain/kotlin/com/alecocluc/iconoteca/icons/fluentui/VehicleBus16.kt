package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleBus16: ImageVector
    get() {
        if (_VehicleBus16 != null) {
            return _VehicleBus16!!
        }
        _VehicleBus16 = ImageVector.Builder(
            name = "VehicleBus16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-1f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(2f, 3.9f)
                curveTo(2f, 2.3f, 3.3f, 1f, 4.9f, 1f)
                horizontalLineToRelative(6.2f)
                curveTo(12.7f, 1f, 14f, 2.3f, 14f, 3.9f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.72f, -0.58f, 1.3f, -1.3f, 1.3f)
                horizontalLineToRelative(-1.4f)
                arcToRelative(1.3f, 1.3f, 0f, false, true, -1.3f, -1.3f)
                verticalLineTo(13f)
                horizontalLineTo(6f)
                verticalLineToRelative(0.7f)
                curveToRelative(0f, 0.72f, -0.58f, 1.3f, -1.3f, 1.3f)
                horizontalLineTo(3.3f)
                arcTo(1.3f, 1.3f, 0f, false, true, 2f, 13.7f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(2f)
                verticalLineTo(3.9f)
                close()
                moveToRelative(11f, 0f)
                arcTo(1.9f, 1.9f, 0f, false, false, 11.1f, 2f)
                horizontalLineTo(4.9f)
                arcTo(1.9f, 1.9f, 0f, false, false, 3f, 3.9f)
                verticalLineTo(8f)
                horizontalLineToRelative(10f)
                verticalLineTo(3.9f)
                close()
                moveTo(11f, 13f)
                verticalLineToRelative(0.7f)
                curveToRelative(0f, 0.17f, 0.13f, 0.3f, 0.3f, 0.3f)
                horizontalLineToRelative(1.4f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.3f, -0.3f)
                verticalLineTo(13f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-8f, 0f)
                verticalLineToRelative(0.7f)
                curveToRelative(0f, 0.17f, 0.13f, 0.3f, 0.3f, 0.3f)
                horizontalLineToRelative(1.4f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.3f, -0.3f)
                verticalLineTo(13f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineToRelative(10f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _VehicleBus16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleBus16: ImageVector? = null
