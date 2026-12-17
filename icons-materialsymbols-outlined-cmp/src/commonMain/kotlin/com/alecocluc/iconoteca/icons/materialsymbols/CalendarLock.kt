package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CalendarLock: ImageVector
    get() {
        if (_CalendarLock != null) {
            return _CalendarLock!!
        }
        _CalendarLock = ImageVector.Builder(
            name = "CalendarLock",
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
                lineTo(840f, 488f)
                lineTo(780f, 488f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                lineTo(573f, 820f)
                lineTo(573f, 880f)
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
                moveTo(675f, 880f)
                quadTo(660f, 880f, 646.5f, 866.5f)
                quadTo(633f, 853f, 633f, 838f)
                lineTo(633f, 716f)
                quadTo(633f, 701f, 646.5f, 687.5f)
                quadTo(660f, 674f, 675f, 674f)
                lineTo(675f, 634f)
                quadTo(675f, 598f, 698.5f, 573f)
                quadTo(722f, 548f, 757f, 548f)
                quadTo(792f, 548f, 815f, 573f)
                quadTo(838f, 598f, 838f, 634f)
                lineTo(838f, 674f)
                lineTo(839f, 674f)
                quadTo(853f, 674f, 866.5f, 687.5f)
                quadTo(880f, 701f, 880f, 716f)
                lineTo(880f, 838f)
                quadTo(880f, 853f, 866.5f, 866.5f)
                quadTo(853f, 880f, 839f, 880f)
                lineTo(675f, 880f)
                close()
                moveTo(715f, 674f)
                lineTo(799f, 674f)
                lineTo(799f, 634f)
                quadTo(799f, 614.45f, 787.5f, 601.23f)
                quadTo(776f, 588f, 756.5f, 588f)
                quadTo(737f, 588f, 726f, 601.23f)
                quadTo(715f, 614.45f, 715f, 634f)
                lineTo(715f, 674f)
                close()
            }
        }.build()
        return _CalendarLock!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarLock: ImageVector? = null
