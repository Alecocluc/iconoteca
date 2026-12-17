package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTruck16: ImageVector
    get() {
        if (_VehicleTruck16 != null) {
            return _VehicleTruck16!!
        }
        _VehicleTruck16 = ImageVector.Builder(
            name = "VehicleTruck16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(7f, 10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(2.7f, 1f)
                curveTo(1.76f, 1f, 1f, 1.76f, 1f, 2.7f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.72f, 0.58f, 1.3f, 1.3f, 1.3f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.7f)
                curveToRelative(0f, 0.72f, 0.58f, 1.3f, 1.3f, 1.3f)
                horizontalLineToRelative(1.4f)
                curveToRelative(0.72f, 0f, 1.3f, -0.58f, 1.3f, -1.3f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.7f)
                curveToRelative(0f, 0.72f, 0.58f, 1.3f, 1.3f, 1.3f)
                horizontalLineToRelative(1.4f)
                curveToRelative(0.72f, 0f, 1.3f, -0.58f, 1.3f, -1.3f)
                verticalLineTo(13f)
                horizontalLineToRelative(0.7f)
                curveToRelative(0.72f, 0f, 1.3f, -0.58f, 1.3f, -1.3f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.94f, -0.76f, -1.7f, -1.7f, -1.7f)
                horizontalLineTo(2.7f)
                close()
                moveTo(10f, 13.7f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.7f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, 0.3f)
                horizontalLineToRelative(-1.4f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, -0.3f)
                close()
                moveTo(6f, 13f)
                verticalLineToRelative(0.7f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, 0.3f)
                horizontalLineTo(4.3f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, -0.3f)
                verticalLineTo(13f)
                horizontalLineToRelative(2f)
                close()
                moveTo(2f, 2.7f)
                curveToRelative(0f, -0.39f, 0.31f, -0.7f, 0.7f, -0.7f)
                horizontalLineToRelative(10.6f)
                curveToRelative(0.39f, 0f, 0.7f, 0.31f, 0.7f, 0.7f)
                verticalLineToRelative(9f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, 0.3f)
                horizontalLineTo(13f)
                verticalLineTo(7.76f)
                curveToRelative(0f, -0.23f, -0.04f, -0.45f, -0.1f, -0.66f)
                lineToRelative(-0.74f, -2.21f)
                arcTo(1.3f, 1.3f, 0f, false, false, 10.92f, 4f)
                horizontalLineTo(5.08f)
                arcToRelative(1.3f, 1.3f, 0f, false, false, -1.24f, 0.89f)
                lineToRelative(-0.73f, 2.2f)
                curveToRelative(-0.07f, 0.22f, -0.11f, 0.44f, -0.11f, 0.67f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.3f, -0.3f)
                verticalLineToRelative(-9f)
                close()
                moveTo(4f, 12f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0.2f, -5f)
                lineToRelative(0.6f, -1.8f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, 0.28f, -0.2f)
                horizontalLineToRelative(5.84f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, 0.29f, 0.2f)
                lineToRelative(0.6f, 1.8f)
                horizontalLineTo(4.19f)
                close()
            }
        }.build()
        return _VehicleTruck16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruck16: ImageVector? = null
