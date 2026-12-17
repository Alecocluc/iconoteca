package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTrailerArrowDown16: ImageVector
    get() {
        if (_VehicleTrailerArrowDown16 != null) {
            return _VehicleTrailerArrowDown16!!
        }
        _VehicleTrailerArrowDown16 = ImageVector.Builder(
            name = "VehicleTrailerArrowDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(5f, 13.29f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(5f, -6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(8.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7f, 11.09f)
                verticalLineTo(8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineToRelative(2.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.77f, 0.6f)
                arcTo(2.4f, 2.4f, 0f, false, true, 1f, 9.62f)
                curveTo(1f, 5.4f, 4.4f, 2f, 8.6f, 2f)
                horizontalLineToRelative(1.9f)
                close()
                moveTo(9f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _VehicleTrailerArrowDown16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTrailerArrowDown16: ImageVector? = null
