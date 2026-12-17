package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TurkishLiraSign: ImageVector
    get() {
        if (_TurkishLiraSign != null) {
            return _TurkishLiraSign!!
        }
        _TurkishLiraSign = ImageVector.Builder(
            name = "TurkishLiraSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 43.6f)
                lineToRelative(121.4f, -34.7f)
                curveToRelative(12.7f, -3.6f, 26f, 3.7f, 29.7f, 16.5f)
                reflectiveCurveToRelative(-3.7f, 26f, -16.5f, 29.7f)
                lineToRelative(-134.6f, 38.5f)
                lineToRelative(0f, 46.1f)
                lineToRelative(121.4f, -34.7f)
                curveToRelative(12.7f, -3.6f, 26f, 3.7f, 29.7f, 16.5f)
                reflectiveCurveToRelative(-3.7f, 26f, -16.5f, 29.7f)
                lineToRelative(-134.6f, 38.5f)
                lineToRelative(0f, 162.5f)
                lineToRelative(72f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                curveToRelative(0f, 88.4f, -71.6f, 160f, -160f, 160f)
                lineToRelative(-104f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -176.2f)
                lineToRelative(-25.4f, 7.3f)
                curveToRelative(-12.7f, 3.6f, -26f, -3.7f, -29.7f, -16.5f)
                reflectiveCurveToRelative(3.7f, -26f, 16.5f, -29.7f)
                lineToRelative(38.6f, -11f)
                lineToRelative(0f, -46.1f)
                lineToRelative(-25.4f, 7.3f)
                curveToRelative(-12.7f, 3.6f, -26f, -3.7f, -29.7f, -16.5f)
                reflectiveCurveToRelative(3.7f, -26f, 16.5f, -29.7f)
                lineToRelative(38.6f, -11f)
                lineToRelative(0f, -61.9f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _TurkishLiraSign!!
    }

@Suppress("ObjectPropertyName")
private var _TurkishLiraSign: ImageVector? = null
