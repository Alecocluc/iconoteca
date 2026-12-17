package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FlaskVial: ImageVector
    get() {
        if (_FlaskVial != null) {
            return _FlaskVial!!
        }
        _FlaskVial = ImageVector.Builder(
            name = "FlaskVial",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184.6f, 411.5f)
                curveToRelative(-3.1f, 7.3f, -5.4f, 14.9f, -6.8f, 22.6f)
                curveToRelative(-14.5f, 8.8f, -31.5f, 13.9f, -49.8f, 13.9f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(32f, 64f)
                curveTo(14.3f, 64f, 0f, 49.7f, 0f, 32f)
                reflectiveCurveTo(14.3f, 0f, 32f, 0f)
                lineTo(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 255.6f)
                lineToRelative(-39.4f, 91.9f)
                close()
                moveTo(96f, 64f)
                lineToRelative(0f, 128f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(352f, 0f)
                lineTo(512f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 153.4f)
                lineToRelative(91.3f, 213f)
                curveToRelative(2.3f, 5.4f, 3.8f, 11.1f, 4.4f, 17f)
                lineToRelative(0.3f, 0.6f)
                lineToRelative(-0.3f, 0f)
                curveToRelative(0.2f, 1.8f, 0.3f, 3.6f, 0.3f, 5.4f)
                curveToRelative(0f, 32.3f, -26.2f, 58.6f, -58.6f, 58.6f)
                lineToRelative(-266.9f, 0f)
                curveToRelative(-32.3f, 0f, -58.6f, -26.2f, -58.6f, -58.6f)
                curveToRelative(0f, -1.8f, 0.1f, -3.6f, 0.3f, -5.4f)
                lineToRelative(-0.3f, 0f)
                lineToRelative(0.3f, -0.6f)
                curveToRelative(0.6f, -5.8f, 2.1f, -11.6f, 4.4f, -17f)
                lineTo(320f, 217.4f)
                lineTo(320f, 64f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(302.3f, 0f, 320f, 0f)
                lineToRelative(32f, 0f)
                close()
                moveTo(453.2f, 242.6f)
                curveToRelative(-3.4f, -8f, -5.2f, -16.5f, -5.2f, -25.2f)
                lineToRelative(0f, -153.4f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 153.4f)
                curveToRelative(0f, 8.7f, -1.8f, 17.2f, -5.2f, 25.2f)
                lineToRelative(-33.2f, 77.4f)
                lineToRelative(140.7f, 0f)
                lineToRelative(-33.2f, -77.4f)
                close()
            }
        }.build()
        return _FlaskVial!!
    }

@Suppress("ObjectPropertyName")
private var _FlaskVial: ImageVector? = null
