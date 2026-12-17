package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.RangeHood: ImageVector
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
                moveTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 552f)
                quadTo(80f, 536f, 86.5f, 521.5f)
                quadTo(93f, 507f, 104f, 496f)
                lineTo(280f, 320f)
                lineTo(280f, 180f)
                quadTo(280f, 155.25f, 297.63f, 137.62f)
                quadTo(315.25f, 120f, 340f, 120f)
                lineTo(620f, 120f)
                quadTo(644.75f, 120f, 662.38f, 137.62f)
                quadTo(680f, 155.25f, 680f, 180f)
                lineTo(680f, 320f)
                lineTo(862f, 502f)
                quadTo(870f, 510f, 875f, 521.28f)
                quadTo(880f, 532.56f, 880f, 545f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(480f, 180f)
                lineTo(340f, 180f)
                lineTo(340f, 319f)
                quadTo(340f, 331.44f, 335f, 342.72f)
                quadTo(330f, 354f, 322f, 362f)
                lineTo(192f, 492f)
                lineTo(768f, 492f)
                lineTo(638f, 362f)
                quadTo(630f, 354f, 625f, 342.72f)
                quadTo(620f, 331.44f, 620f, 319f)
                lineTo(620f, 180f)
                lineTo(480f, 180f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 552f)
                lineTo(140f, 552f)
                lineTo(140f, 740f)
                close()
                moveTo(420f, 666f)
                quadTo(412f, 666f, 406f, 660f)
                quadTo(400f, 654f, 400f, 646f)
                quadTo(400f, 638f, 406f, 632f)
                quadTo(412f, 626f, 420f, 626f)
                lineTo(540f, 626f)
                quadTo(548f, 626f, 554f, 632f)
                quadTo(560f, 638f, 560f, 646f)
                quadTo(560f, 654f, 554f, 660f)
                quadTo(548f, 666f, 540f, 666f)
                lineTo(420f, 666f)
                close()
            }
        }.build()
        return _RangeHood!!
    }

@Suppress("ObjectPropertyName")
private var _RangeHood: ImageVector? = null
