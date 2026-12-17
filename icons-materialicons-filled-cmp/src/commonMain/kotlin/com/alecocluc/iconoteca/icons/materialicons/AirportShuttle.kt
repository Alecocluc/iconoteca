package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AirportShuttle: ImageVector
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
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 1.65f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.35f, 3f, -3f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0f, 1.65f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.35f, 3f, -3f)
                horizontalLineTo(23f)
                verticalLineToRelative(-5f)
                lineToRelative(-6f, -6f)
                close()
                moveTo(3f, 11f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                close()
                moveToRelative(3f, 6.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(7f, -6.5f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4.5f, 6.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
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
