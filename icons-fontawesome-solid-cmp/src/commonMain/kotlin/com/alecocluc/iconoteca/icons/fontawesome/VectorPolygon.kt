package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VectorPolygon: ImageVector
    get() {
        if (_VectorPolygon != null) {
            return _VectorPolygon!!
        }
        _VectorPolygon = ImageVector.Builder(
            name = "VectorPolygon",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 0f)
                curveToRelative(23.7f, 0f, 44.4f, 12.9f, 55.4f, 32f)
                lineToRelative(273.1f, 0f)
                curveToRelative(11.1f, -19.1f, 31.7f, -32f, 55.4f, -32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                curveToRelative(0f, 34f, -26.5f, 61.8f, -60f, 63.9f)
                lineToRelative(-2.1f, 2.9f)
                lineToRelative(-71.5f, 99.1f)
                curveToRelative(3.6f, 8f, 5.6f, 16.9f, 5.6f, 26.2f)
                reflectiveCurveToRelative(-2f, 18.2f, -5.6f, 26.2f)
                lineToRelative(2.2f, 3.1f)
                lineToRelative(69.3f, 96f)
                lineToRelative(2.1f, 2.9f)
                curveToRelative(33.5f, 2.1f, 60f, 29.9f, 60f, 63.9f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                curveToRelative(-23.7f, 0f, -44.4f, -12.9f, -55.4f, -32f)
                lineToRelative(-273.1f, 0f)
                curveToRelative(-11.1f, 19.1f, -31.7f, 32f, -55.4f, 32f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -23.7f, 12.9f, -44.4f, 32f, -55.4f)
                lineToRelative(0f, -273.1f)
                curveTo(12.9f, 108.4f, 0f, 87.7f, 0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                close()
                moveTo(394.2f, 413.4f)
                lineToRelative(-65.5f, -90.6f)
                lineToRelative(-2.2f, -3.1f)
                curveToRelative(-2.1f, 0.2f, -4.3f, 0.3f, -6.5f, 0.3f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                reflectiveCurveToRelative(28.7f, -64f, 64f, -64f)
                curveToRelative(2.2f, 0f, 4.4f, 0.1f, 6.5f, 0.3f)
                lineToRelative(67.7f, -93.7f)
                curveToRelative(-0.6f, -0.9f, -1.1f, -1.7f, -1.6f, -2.6f)
                lineTo(119.4f, 96f)
                curveToRelative(-5.6f, 9.7f, -13.7f, 17.8f, -23.4f, 23.4f)
                lineToRelative(0f, 273.1f)
                curveToRelative(9.7f, 5.6f, 17.8f, 13.7f, 23.4f, 23.4f)
                lineToRelative(273.1f, 0f)
                curveToRelative(0.5f, -0.9f, 1.1f, -1.8f, 1.6f, -2.6f)
                close()
            }
        }.build()
        return _VectorPolygon!!
    }

@Suppress("ObjectPropertyName")
private var _VectorPolygon: ImageVector? = null
