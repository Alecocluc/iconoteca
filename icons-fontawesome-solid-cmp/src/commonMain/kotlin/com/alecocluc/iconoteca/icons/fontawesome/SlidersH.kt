package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SlidersH: ImageVector
    get() {
        if (_SlidersH != null) {
            return _SlidersH!!
        }
        _SlidersH = ImageVector.Builder(
            name = "SlidersH",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 64f)
                curveTo(14.3f, 64f, 0f, 78.3f, 0f, 96f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(86.7f, 0f)
                curveToRelative(12.3f, 28.3f, 40.5f, 48f, 73.3f, 48f)
                reflectiveCurveToRelative(61f, -19.7f, 73.3f, -48f)
                lineTo(480f, 128f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(265.3f, 64f)
                curveTo(253f, 35.7f, 224.8f, 16f, 192f, 16f)
                reflectiveCurveToRelative(-61f, 19.7f, -73.3f, 48f)
                lineTo(32f, 64f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(246.7f, 0f)
                curveToRelative(12.3f, 28.3f, 40.5f, 48f, 73.3f, 48f)
                reflectiveCurveToRelative(61f, -19.7f, 73.3f, -48f)
                lineToRelative(54.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-54.7f, 0f)
                curveToRelative(-12.3f, -28.3f, -40.5f, -48f, -73.3f, -48f)
                reflectiveCurveToRelative(-61f, 19.7f, -73.3f, 48f)
                lineTo(32f, 224f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(54.7f, 0f)
                curveToRelative(12.3f, 28.3f, 40.5f, 48f, 73.3f, 48f)
                reflectiveCurveToRelative(61f, -19.7f, 73.3f, -48f)
                lineTo(480f, 448f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-246.7f, 0f)
                curveToRelative(-12.3f, -28.3f, -40.5f, -48f, -73.3f, -48f)
                reflectiveCurveToRelative(-61f, 19.7f, -73.3f, 48f)
                lineTo(32f, 384f)
                close()
            }
        }.build()
        return _SlidersH!!
    }

@Suppress("ObjectPropertyName")
private var _SlidersH: ImageVector? = null
