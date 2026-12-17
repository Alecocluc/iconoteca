package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CalendarClock: ImageVector
    get() {
        if (_CalendarClock != null) {
            return _CalendarClock!!
        }
        _CalendarClock = ImageVector.Builder(
            name = "CalendarClock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 200f)
                quadTo(120f, 176f, 138f, 158f)
                quadTo(156f, 140f, 180f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 112f)
                quadTo(245f, 98.4f, 254.48f, 89.2f)
                quadTo(263.96f, 80f, 277.98f, 80f)
                quadTo(292f, 80f, 301f, 89.2f)
                quadTo(310f, 98.4f, 310f, 112f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 112f)
                quadTo(650f, 98.4f, 659.48f, 89.2f)
                quadTo(668.96f, 80f, 682.98f, 80f)
                quadTo(697f, 80f, 706f, 89.2f)
                quadTo(715f, 98.4f, 715f, 112f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 477f)
                quadTo(840f, 489.75f, 831.32f, 498.37f)
                quadTo(822.65f, 507f, 809.82f, 507f)
                quadTo(797f, 507f, 788.5f, 498.37f)
                quadTo(780f, 489.75f, 780f, 477f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                lineTo(486f, 820f)
                quadTo(498.75f, 820f, 507.38f, 828.68f)
                quadTo(516f, 837.35f, 516f, 850.18f)
                quadTo(516f, 863f, 507.38f, 871.5f)
                quadTo(498.75f, 880f, 486f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(597.5f, 864.5f)
                quadTo(542f, 809f, 542f, 731f)
                quadTo(542f, 653f, 597.5f, 597.5f)
                quadTo(653f, 542f, 731f, 542f)
                quadTo(809f, 542f, 864.5f, 597.5f)
                quadTo(920f, 653f, 920f, 731f)
                quadTo(920f, 809f, 864.5f, 864.5f)
                quadTo(809f, 920f, 731f, 920f)
                quadTo(653f, 920f, 597.5f, 864.5f)
                close()
                moveTo(742f, 729f)
                lineTo(742f, 636.08f)
                quadTo(742f, 628f, 736.5f, 622.5f)
                quadTo(731f, 617f, 723f, 617f)
                quadTo(715f, 617f, 709f, 622.7f)
                quadTo(703f, 628.4f, 703f, 636f)
                lineTo(703f, 731f)
                quadTo(703f, 736.57f, 705f, 741.78f)
                quadTo(707f, 747f, 711f, 752f)
                lineTo(775f, 818f)
                quadTo(781f, 824f, 789f, 824f)
                quadTo(797f, 824f, 803f, 818f)
                quadTo(809f, 812f, 809f, 804f)
                quadTo(809f, 796f, 803f, 790f)
                lineTo(742f, 729f)
                close()
            }
        }.build()
        return _CalendarClock!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarClock: ImageVector? = null
