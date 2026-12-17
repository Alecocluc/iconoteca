package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CarFanMidLeft: ImageVector
    get() {
        if (_CarFanMidLeft != null) {
            return _CarFanMidLeft!!
        }
        _CarFanMidLeft = ImageVector.Builder(
            name = "CarFanMidLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(538f, 920f)
                lineTo(419f, 718f)
                lineTo(145f, 718f)
                quadTo(123.34f, 718f, 106.54f, 704.5f)
                quadTo(89.73f, 691f, 86f, 670f)
                lineTo(40f, 432f)
                quadTo(32f, 388f, 59.7f, 354.5f)
                quadTo(87.4f, 321f, 131f, 321f)
                quadTo(163.07f, 321f, 188.53f, 341.5f)
                quadTo(214f, 362f, 223f, 394f)
                lineTo(285f, 617f)
                lineTo(396f, 617f)
                quadTo(412.34f, 617f, 426.09f, 624.87f)
                quadTo(439.83f, 632.75f, 448f, 647f)
                lineTo(590f, 890f)
                lineTo(538f, 920f)
                close()
                moveTo(111.2f, 262f)
                quadTo(82f, 262f, 61f, 241.2f)
                quadTo(40f, 220.41f, 40f, 191.2f)
                quadTo(40f, 162f, 60.8f, 141f)
                quadTo(81.59f, 120f, 110.8f, 120f)
                quadTo(140f, 120f, 161f, 140.8f)
                quadTo(182f, 161.59f, 182f, 190.8f)
                quadTo(182f, 220f, 161.2f, 241f)
                quadTo(140.41f, 262f, 111.2f, 262f)
                close()
                moveTo(686f, 460f)
                lineTo(496f, 269f)
                lineTo(686f, 80f)
                lineTo(728f, 122f)
                lineTo(611f, 239f)
                lineTo(880f, 239f)
                lineTo(880f, 299f)
                lineTo(612f, 299f)
                lineTo(728f, 418f)
                lineTo(686f, 460f)
                close()
            }
        }.build()
        return _CarFanMidLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CarFanMidLeft: ImageVector? = null
