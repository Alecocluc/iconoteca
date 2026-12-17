package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Restroom: ImageVector
    get() {
        if (_Restroom != null) {
            return _Restroom!!
        }
        _Restroom = ImageVector.Builder(
            name = "Restroom",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 48f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveToRelative(40f, 304f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -154.8f)
                curveToRelative(-8.1f, 9.2f, -21.1f, 13.2f, -33.5f, 9.4f)
                curveToRelative(-16.9f, -5.3f, -26.3f, -23.2f, -21f, -40.1f)
                lineToRelative(29.7f, -95.2f)
                curveTo(44.4f, 156.9f, 83.6f, 128f, 128f, 128f)
                reflectiveCurveToRelative(83.6f, 28.9f, 96.8f, 71.2f)
                lineToRelative(29.7f, 95.2f)
                curveToRelative(5.3f, 16.9f, -4.1f, 34.8f, -21f, 40.1f)
                curveToRelative(-12.4f, 3.9f, -25.4f, -0.2f, -33.5f, -9.4f)
                lineTo(200f, 480f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(-16f, 0f)
                close()
                moveTo(320f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 464f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -464f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(464f, 48f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveTo(440f, 480f)
                lineToRelative(0f, -96f)
                lineToRelative(-17.8f, 0f)
                curveToRelative(-10.9f, 0f, -18.6f, -10.7f, -15.2f, -21.1f)
                lineToRelative(9f, -26.9f)
                curveToRelative(-3.2f, 0f, -6.4f, -0.5f, -9.5f, -1.5f)
                curveToRelative(-16.9f, -5.3f, -26.3f, -23.2f, -21f, -40.1f)
                lineToRelative(29.7f, -95.2f)
                curveTo(428.4f, 156.9f, 467.6f, 128f, 512f, 128f)
                reflectiveCurveToRelative(83.6f, 28.9f, 96.8f, 71.2f)
                lineToRelative(29.7f, 95.2f)
                curveToRelative(5.3f, 16.9f, -4.1f, 34.8f, -21f, 40.1f)
                curveToRelative(-3.2f, 1f, -6.4f, 1.5f, -9.5f, 1.5f)
                lineToRelative(9f, 26.9f)
                curveToRelative(3.5f, 10.4f, -4.3f, 21.1f, -15.2f, 21.1f)
                lineToRelative(-17.8f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _Restroom!!
    }

@Suppress("ObjectPropertyName")
private var _Restroom: ImageVector? = null
