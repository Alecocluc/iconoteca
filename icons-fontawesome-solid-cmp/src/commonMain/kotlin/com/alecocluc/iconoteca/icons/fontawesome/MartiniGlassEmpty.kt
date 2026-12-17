package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MartiniGlassEmpty: ImageVector
    get() {
        if (_MartiniGlassEmpty != null) {
            return _MartiniGlassEmpty!!
        }
        _MartiniGlassEmpty = ImageVector.Builder(
            name = "MartiniGlassEmpty",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(19.1f, 32f, 7.4f, 39.8f, 2.4f, 51.8f)
                reflectiveCurveTo(0.2f, 77.5f, 9.4f, 86.6f)
                lineToRelative(214.6f, 214.6f)
                lineToRelative(0f, 146.7f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -146.7f)
                lineToRelative(214.6f, -214.6f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(492.9f, 32f, 480f, 32f)
                lineTo(32f, 32f)
                close()
                moveTo(256f, 242.7f)
                lineTo(109.3f, 96f)
                lineTo(402.7f, 96f)
                lineTo(256f, 242.7f)
                close()
            }
        }.build()
        return _MartiniGlassEmpty!!
    }

@Suppress("ObjectPropertyName")
private var _MartiniGlassEmpty: ImageVector? = null
