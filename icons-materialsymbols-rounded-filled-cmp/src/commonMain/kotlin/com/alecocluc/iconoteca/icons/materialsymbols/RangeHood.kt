package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RangeHood: ImageVector
    get() {
        if (_RangeHood != null) {
            return _RangeHood!!
        }
        _RangeHood = ImageVector.Builder(
            name = "RangeHood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162f, 492f)
                quadTo(147f, 492f, 141f, 478.5f)
                quadTo(135f, 465f, 146f, 454f)
                lineTo(280f, 320f)
                lineTo(280f, 180f)
                quadTo(280f, 155f, 297.5f, 137.5f)
                quadTo(315f, 120f, 340f, 120f)
                lineTo(620f, 120f)
                quadTo(645f, 120f, 662.5f, 137.5f)
                quadTo(680f, 155f, 680f, 180f)
                lineTo(680f, 320f)
                lineTo(813f, 454f)
                quadTo(824f, 465f, 818f, 478.5f)
                quadTo(812f, 492f, 797f, 492f)
                lineTo(162f, 492f)
                close()
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 582f)
                quadTo(80f, 569f, 88.5f, 560.5f)
                quadTo(97f, 552f, 110f, 552f)
                lineTo(850f, 552f)
                quadTo(863f, 552f, 871.5f, 560.5f)
                quadTo(880f, 569f, 880f, 582f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(420f, 666f)
                lineTo(540f, 666f)
                quadTo(548f, 666f, 554f, 660f)
                quadTo(560f, 654f, 560f, 646f)
                quadTo(560f, 638f, 554f, 632f)
                quadTo(548f, 626f, 540f, 626f)
                lineTo(420f, 626f)
                quadTo(412f, 626f, 406f, 632f)
                quadTo(400f, 638f, 400f, 646f)
                quadTo(400f, 654f, 406f, 660f)
                quadTo(412f, 666f, 420f, 666f)
                close()
            }
        }.build()
        return _RangeHood!!
    }

@Suppress("ObjectPropertyName")
private var _RangeHood: ImageVector? = null
