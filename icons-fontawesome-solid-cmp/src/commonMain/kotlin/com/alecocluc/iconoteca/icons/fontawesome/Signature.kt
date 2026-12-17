package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Signature: ImageVector
    get() {
        if (_Signature != null) {
            return _Signature!!
        }
        _Signature = ImageVector.Builder(
            name = "Signature",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 128f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 7.8f)
                curveToRelative(0f, 27.7f, -2.4f, 55.3f, -7.1f, 82.5f)
                lineToRelative(-84.4f, 25.3f)
                curveToRelative(-40.6f, 12.2f, -68.4f, 49.6f, -68.4f, 92f)
                lineToRelative(0f, 32.4f)
                lineToRelative(-72f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(72.5f, 0f)
                curveToRelative(4.2f, 36f, 34.8f, 64f, 72f, 64f)
                curveToRelative(26f, 0f, 50f, -13.9f, 62.9f, -36.5f)
                lineToRelative(13.9f, -24.3f)
                curveToRelative(26.8f, -47f, 46.5f, -97.7f, 58.4f, -150.5f)
                lineToRelative(94.4f, -28.3f)
                lineToRelative(-12.5f, 37.5f)
                curveToRelative(-3.3f, 9.8f, -1.6f, 20.5f, 4.4f, 28.8f)
                reflectiveCurveTo(405.7f, 320f, 416f, 320f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-83.6f, 0f)
                lineToRelative(18f, -53.9f)
                curveToRelative(3.8f, -11.3f, 0.9f, -23.8f, -7.4f, -32.4f)
                reflectiveCurveToRelative(-20.7f, -11.8f, -32.2f, -8.4f)
                lineTo(316.4f, 198.1f)
                curveToRelative(2.4f, -20.7f, 3.6f, -41.4f, 3.6f, -62.3f)
                lineToRelative(0f, -7.8f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(-9.2f, 177f)
                lineToRelative(49f, -14.7f)
                curveToRelative(-10.4f, 33.8f, -24.5f, 66.4f, -42.1f, 97.2f)
                lineToRelative(-13.9f, 24.3f)
                curveToRelative(-1.5f, 2.6f, -4.3f, 4.3f, -7.4f, 4.3f)
                curveToRelative(-4.7f, 0f, -8.5f, -3.8f, -8.5f, -8.5f)
                lineToRelative(0f, -71.9f)
                curveToRelative(0f, -14.1f, 9.3f, -26.6f, 22.8f, -30.7f)
                close()
                moveTo(616f, 416f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-292.9f, 0f)
                curveToRelative(-6.5f, 16.3f, -13.7f, 32.3f, -21.6f, 48f)
                lineTo(616f, 416f)
                close()
            }
        }.build()
        return _Signature!!
    }

@Suppress("ObjectPropertyName")
private var _Signature: ImageVector? = null
