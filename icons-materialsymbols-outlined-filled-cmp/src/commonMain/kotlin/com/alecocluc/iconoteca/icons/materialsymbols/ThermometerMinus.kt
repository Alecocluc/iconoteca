package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ThermometerMinus: ImageVector
    get() {
        if (_ThermometerMinus != null) {
            return _ThermometerMinus!!
        }
        _ThermometerMinus = ImageVector.Builder(
            name = "ThermometerMinus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 310f)
                lineTo(560f, 250f)
                lineTo(880f, 250f)
                lineTo(880f, 310f)
                lineTo(560f, 310f)
                close()
                moveTo(320f, 840f)
                quadTo(244.47f, 840f, 191.24f, 786.76f)
                quadTo(138f, 733.53f, 138f, 658f)
                quadTo(138f, 608.9f, 162f, 566.45f)
                quadTo(186f, 524f, 228f, 498f)
                lineTo(228f, 212f)
                quadTo(228f, 173.67f, 254.76f, 146.83f)
                quadTo(281.53f, 120f, 319.76f, 120f)
                quadTo(358f, 120f, 385f, 146.83f)
                quadTo(412f, 173.67f, 412f, 212f)
                lineTo(412f, 498f)
                quadTo(454f, 524f, 478f, 566.45f)
                quadTo(502f, 608.9f, 502f, 658f)
                quadTo(502f, 733.53f, 448.77f, 786.76f)
                quadTo(395.53f, 840f, 320f, 840f)
                close()
                moveTo(198f, 658f)
                lineTo(442f, 658f)
                quadTo(442f, 620f, 424f, 587.5f)
                quadTo(406f, 555f, 372f, 540f)
                lineTo(352f, 531f)
                lineTo(352f, 212f)
                quadTo(352f, 198.4f, 342.8f, 189.2f)
                quadTo(333.6f, 180f, 320f, 180f)
                quadTo(306.4f, 180f, 297.2f, 189.2f)
                quadTo(288f, 198.4f, 288f, 212f)
                lineTo(288f, 531f)
                lineTo(268f, 540f)
                quadTo(234f, 555f, 216f, 587.59f)
                quadTo(198f, 620.19f, 198f, 658f)
                close()
            }
        }.build()
        return _ThermometerMinus!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerMinus: ImageVector? = null
