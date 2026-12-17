package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CalendarCheck: ImageVector
    get() {
        if (_CalendarCheck != null) {
            return _CalendarCheck!!
        }
        _CalendarCheck = ImageVector.Builder(
            name = "CalendarCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 200f)
                quadTo(120f, 176f, 138f, 158f)
                quadTo(156f, 140f, 180f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 112f)
                quadTo(245f, 98.4f, 254f, 89.2f)
                quadTo(263f, 80f, 277.02f, 80f)
                quadTo(291.04f, 80f, 300.52f, 89.2f)
                quadTo(310f, 98.4f, 310f, 112f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 112f)
                quadTo(650f, 98.4f, 659f, 89.2f)
                quadTo(668f, 80f, 682.02f, 80f)
                quadTo(696.04f, 80f, 705.52f, 89.2f)
                quadTo(715f, 98.4f, 715f, 112f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 562f)
                quadTo(840f, 574.75f, 831.32f, 583.37f)
                quadTo(822.65f, 592f, 809.82f, 592f)
                quadTo(797f, 592f, 788.5f, 583.37f)
                quadTo(780f, 574.75f, 780f, 562f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                lineTo(507f, 820f)
                quadTo(520.08f, 820f, 528.54f, 828.68f)
                quadTo(537f, 837.35f, 537f, 850.18f)
                quadTo(537f, 863f, 528.38f, 871.5f)
                quadTo(519.75f, 880f, 507f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(672f, 815f)
                lineTo(826f, 661f)
                quadTo(835f, 652f, 847f, 652f)
                quadTo(859f, 652f, 868f, 661.05f)
                quadTo(877f, 670.11f, 877f, 682.55f)
                quadTo(877f, 695f, 868f, 704f)
                lineTo(693f, 879f)
                quadTo(684.2f, 888f, 672.1f, 888f)
                quadTo(660f, 888f, 651f, 879f)
                lineTo(563f, 791f)
                quadTo(554f, 782.2f, 554f, 770.1f)
                quadTo(554f, 758f, 563.05f, 749f)
                quadTo(572.11f, 740f, 584.55f, 740f)
                quadTo(597f, 740f, 606f, 749f)
                lineTo(672f, 815f)
                close()
            }
        }.build()
        return _CalendarCheck!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheck: ImageVector? = null
