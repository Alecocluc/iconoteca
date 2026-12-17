package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ThermometerLoss: ImageVector
    get() {
        if (_ThermometerLoss != null) {
            return _ThermometerLoss!!
        }
        _ThermometerLoss = ImageVector.Builder(
            name = "ThermometerLoss",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(590f, 310f)
                quadTo(577.25f, 310f, 568.63f, 301.32f)
                quadTo(560f, 292.65f, 560f, 279.82f)
                quadTo(560f, 267f, 568.63f, 258.5f)
                quadTo(577.25f, 250f, 590f, 250f)
                lineTo(850f, 250f)
                quadTo(862.75f, 250f, 871.38f, 258.68f)
                quadTo(880f, 267.35f, 880f, 280.18f)
                quadTo(880f, 293f, 871.38f, 301.5f)
                quadTo(862.75f, 310f, 850f, 310f)
                lineTo(590f, 310f)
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
                moveTo(320.12f, 781f)
                quadTo(371f, 781f, 406.5f, 745.12f)
                quadTo(442f, 709.25f, 442f, 658f)
                quadTo(442f, 620.19f, 424f, 587.59f)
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
                quadTo(198f, 709.25f, 233.62f, 745.12f)
                quadTo(269.24f, 781f, 320.12f, 781f)
                close()
                moveTo(320f, 658f)
                close()
            }
        }.build()
        return _ThermometerLoss!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerLoss: ImageVector? = null
