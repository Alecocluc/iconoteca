package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CalendarClock: ImageVector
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
                lineTo(245f, 80f)
                lineTo(310f, 80f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 80f)
                lineTo(715f, 80f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 507f)
                quadTo(825.83f, 499.71f, 810.92f, 494.86f)
                quadTo(796f, 490f, 780f, 487f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                lineTo(499f, 820f)
                quadTo(505f, 837f, 513f, 851.5f)
                quadTo(521f, 866f, 532f, 880f)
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
                moveTo(789.24f, 832f)
                lineTo(817f, 804f)
                lineTo(742f, 729f)
                lineTo(742f, 617f)
                lineTo(703f, 617f)
                lineTo(703f, 743f)
                lineTo(789.24f, 832f)
                close()
            }
        }.build()
        return _CalendarClock!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarClock: ImageVector? = null
