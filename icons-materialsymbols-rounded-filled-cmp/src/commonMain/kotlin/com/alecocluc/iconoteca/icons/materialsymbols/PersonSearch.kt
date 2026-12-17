package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonSearch: ImageVector
    get() {
        if (_PersonSearch != null) {
            return _PersonSearch!!
        }
        _PersonSearch = ImageVector.Builder(
            name = "PersonSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 460f)
                quadTo(378f, 460f, 334f, 416f)
                quadTo(290f, 372f, 290f, 310f)
                quadTo(290f, 247f, 334f, 203.5f)
                quadTo(378f, 160f, 440f, 160f)
                quadTo(503f, 160f, 546.5f, 203.5f)
                quadTo(590f, 247f, 590f, 310f)
                quadTo(590f, 372f, 546.5f, 416f)
                quadTo(503f, 460f, 440f, 460f)
                close()
                moveTo(877f, 919f)
                lineTo(758f, 800f)
                quadTo(735f, 817f, 710.5f, 823.5f)
                quadTo(686f, 830f, 660f, 830f)
                quadTo(589f, 830f, 539.5f, 780.5f)
                quadTo(490f, 731f, 490f, 660f)
                quadTo(490f, 589f, 539.5f, 539.5f)
                quadTo(589f, 490f, 660f, 490f)
                quadTo(731f, 490f, 780.5f, 539.5f)
                quadTo(830f, 589f, 830f, 660f)
                quadTo(830f, 686f, 823.5f, 710.5f)
                quadTo(817f, 735f, 800f, 758f)
                lineTo(919f, 877f)
                quadTo(928f, 886f, 928f, 898f)
                quadTo(928f, 910f, 919f, 919f)
                quadTo(910f, 928f, 898f, 928f)
                quadTo(886f, 928f, 877f, 919f)
                close()
                moveTo(738.5f, 738.5f)
                quadTo(770f, 707f, 770f, 660f)
                quadTo(770f, 613f, 738.5f, 581.5f)
                quadTo(707f, 550f, 660f, 550f)
                quadTo(613f, 550f, 581.5f, 581.5f)
                quadTo(550f, 613f, 550f, 660f)
                quadTo(550f, 707f, 581.5f, 738.5f)
                quadTo(613f, 770f, 660f, 770f)
                quadTo(707f, 770f, 738.5f, 738.5f)
                close()
                moveTo(180f, 800f)
                quadTo(155f, 800f, 137.5f, 782.5f)
                quadTo(120f, 765f, 120f, 740f)
                lineTo(120f, 706f)
                quadTo(120f, 669f, 137.5f, 643f)
                quadTo(155f, 617f, 188f, 600f)
                quadTo(231f, 579f, 298f, 560f)
                quadTo(365f, 541f, 437f, 540f)
                quadTo(446f, 540f, 450.5f, 548f)
                quadTo(455f, 556f, 451f, 564f)
                quadTo(440f, 587f, 435f, 611f)
                quadTo(430f, 635f, 430f, 659f)
                quadTo(430f, 688f, 437.5f, 717f)
                quadTo(445f, 746f, 459f, 772f)
                quadTo(464f, 782f, 459.5f, 791f)
                quadTo(455f, 800f, 444f, 800f)
                lineTo(180f, 800f)
                close()
            }
        }.build()
        return _PersonSearch!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSearch: ImageVector? = null
