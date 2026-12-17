package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AirportShuttle: ImageVector
    get() {
        if (_AirportShuttle != null) {
            return _AirportShuttle!!
        }
        _AirportShuttle = ImageVector.Builder(
            name = "AirportShuttle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5f)
                horizontalLineTo(1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-5f)
                lineToRelative(-6f, -6f)
                close()
                moveTo(3f, 11f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                close()
                moveToRelative(3f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(13f, 11f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(15f, 11f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                lineToRelative(4f, 4f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _AirportShuttle!!
    }

@Suppress("ObjectPropertyName")
private var _AirportShuttle: ImageVector? = null
