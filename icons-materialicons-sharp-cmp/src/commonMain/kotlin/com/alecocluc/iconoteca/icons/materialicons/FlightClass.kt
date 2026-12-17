package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FlightClass: ImageVector
    get() {
        if (_FlightClass != null) {
            return _FlightClass!!
        }
        _FlightClass = ImageVector.Builder(
            name = "FlightClass",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(6f)
                verticalLineTo(4f)
                close()
                moveTo(9.5f, 16f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                lineTo(5f, 8f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                lineToRelative(2.5f, 8f)
                close()
                moveTo(8f, 19f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _FlightClass!!
    }

@Suppress("ObjectPropertyName")
private var _FlightClass: ImageVector? = null
