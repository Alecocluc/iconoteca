package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Infinity: ImageVector
    get() {
        if (_Infinity != null) {
            return _Infinity!!
        }
        _Infinity = ImageVector.Builder(
            name = "Infinity",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                curveToRelative(0f, -88.4f, 71.6f, -160f, 160f, -160f)
                curveToRelative(50.4f, 0f, 97.8f, 23.7f, 128f, 64f)
                lineToRelative(32f, 42.7f)
                lineToRelative(32f, -42.7f)
                curveToRelative(30.2f, -40.3f, 77.6f, -64f, 128f, -64f)
                curveToRelative(88.4f, 0f, 160f, 71.6f, 160f, 160f)
                reflectiveCurveTo(568.4f, 416f, 480f, 416f)
                curveToRelative(-50.4f, 0f, -97.8f, -23.7f, -128f, -64f)
                lineToRelative(-32f, -42.7f)
                lineToRelative(-32f, 42.7f)
                curveToRelative(-30.2f, 40.3f, -77.6f, 64f, -128f, 64f)
                curveToRelative(-88.4f, 0f, -160f, -71.6f, -160f, -160f)
                close()
                moveToRelative(280f, 0f)
                lineToRelative(-43.2f, -57.6f)
                curveToRelative(-18.1f, -24.2f, -46.6f, -38.4f, -76.8f, -38.4f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                reflectiveCurveToRelative(43f, 96f, 96f, 96f)
                curveToRelative(30.2f, 0f, 58.7f, -14.2f, 76.8f, -38.4f)
                lineTo(280f, 256f)
                close()
                moveToRelative(80f, 0f)
                lineToRelative(43.2f, 57.6f)
                curveToRelative(18.1f, 24.2f, 46.6f, 38.4f, 76.8f, 38.4f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                reflectiveCurveToRelative(-43f, -96f, -96f, -96f)
                curveToRelative(-30.2f, 0f, -58.7f, 14.2f, -76.8f, 38.4f)
                lineTo(360f, 256f)
                close()
            }
        }.build()
        return _Infinity!!
    }

@Suppress("ObjectPropertyName")
private var _Infinity: ImageVector? = null
