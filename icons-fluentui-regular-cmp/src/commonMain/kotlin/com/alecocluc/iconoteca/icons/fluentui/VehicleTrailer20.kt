package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTrailer20: ImageVector
    get() {
        if (_VehicleTrailer20 != null) {
            return _VehicleTrailer20!!
        }
        _VehicleTrailer20 = ImageVector.Builder(
            name = "VehicleTrailer20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.15f, 3f)
                arcTo(3f, 3f, 0f, false, true, 16f, 6f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineTo(8.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.9f, 0f)
                horizontalLineTo(4f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, -9f)
                horizontalLineToRelative(3.15f)
                close()
                moveTo(6.5f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(10f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.9f, 0f)
                horizontalLineTo(15f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.8f, -1.99f)
                lineTo(13f, 4f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-3f, 4f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _VehicleTrailer20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTrailer20: ImageVector? = null
