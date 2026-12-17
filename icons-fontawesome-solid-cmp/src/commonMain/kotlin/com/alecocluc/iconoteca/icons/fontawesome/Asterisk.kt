package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Asterisk: ImageVector
    get() {
        if (_Asterisk != null) {
            return _Asterisk!!
        }
        _Asterisk = ImageVector.Builder(
            name = "Asterisk",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 168.6f)
                lineToRelative(144f, -83.1f)
                curveToRelative(15.3f, -8.8f, 34.9f, -3.6f, 43.7f, 11.7f)
                reflectiveCurveToRelative(3.6f, 34.9f, -11.7f, 43.7f)
                lineTo(288f, 256f)
                lineTo(432f, 339.1f)
                curveToRelative(15.3f, 8.8f, 20.6f, 28.4f, 11.7f, 43.7f)
                reflectiveCurveToRelative(-28.4f, 20.6f, -43.7f, 11.7f)
                lineTo(256f, 311.4f)
                lineTo(256f, 480f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -168.6f)
                lineToRelative(-144f, 83.1f)
                curveToRelative(-15.3f, 8.8f, -34.9f, 3.6f, -43.7f, -11.7f)
                reflectiveCurveTo(0.7f, 348f, 16f, 339.1f)
                lineTo(160f, 256f)
                lineTo(16f, 172.9f)
                curveTo(0.7f, 164f, -4.5f, 144.5f, 4.3f, 129.1f)
                reflectiveCurveTo(32.7f, 108.6f, 48f, 117.4f)
                lineTo(192f, 200.6f)
                lineTo(192f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null
