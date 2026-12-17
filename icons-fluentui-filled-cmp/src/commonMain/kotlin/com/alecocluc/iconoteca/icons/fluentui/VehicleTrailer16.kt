package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleTrailer16: ImageVector
    get() {
        if (_VehicleTrailer16 != null) {
            return _VehicleTrailer16!!
        }
        _VehicleTrailer16 = ImageVector.Builder(
            name = "VehicleTrailer16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-0.04f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -2f, -2.35f)
                curveTo(1f, 5.4f, 4.4f, 2f, 8.6f, 2f)
                horizontalLineToRelative(1.9f)
                close()
                moveTo(5f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(4f, -7f)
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
        return _VehicleTrailer16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTrailer16: ImageVector? = null
