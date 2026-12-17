package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CalendarViewWeek: ImageVector
    get() {
        if (_CalendarViewWeek != null) {
            return _CalendarViewWeek!!
        }
        _CalendarViewWeek = ImageVector.Builder(
            name = "CalendarViewWeek",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(566f, 800f)
                quadTo(542.2f, 800f, 526.1f, 783.9f)
                quadTo(510f, 767.8f, 510f, 744f)
                lineTo(510f, 216f)
                quadTo(510f, 192.2f, 526.1f, 176.1f)
                quadTo(542.2f, 160f, 566f, 160f)
                lineTo(609f, 160f)
                quadTo(632.8f, 160f, 648.9f, 176.1f)
                quadTo(665f, 192.2f, 665f, 216f)
                lineTo(665f, 744f)
                quadTo(665f, 767.8f, 648.9f, 783.9f)
                quadTo(632.8f, 800f, 609f, 800f)
                lineTo(566f, 800f)
                close()
                moveTo(351f, 800f)
                quadTo(327.2f, 800f, 311.1f, 783.9f)
                quadTo(295f, 767.8f, 295f, 744f)
                lineTo(295f, 216f)
                quadTo(295f, 192.2f, 311.1f, 176.1f)
                quadTo(327.2f, 160f, 351f, 160f)
                lineTo(394f, 160f)
                quadTo(417.8f, 160f, 433.9f, 176.1f)
                quadTo(450f, 192.2f, 450f, 216f)
                lineTo(450f, 744f)
                quadTo(450f, 767.8f, 433.9f, 783.9f)
                quadTo(417.8f, 800f, 394f, 800f)
                lineTo(351f, 800f)
                close()
                moveTo(136f, 800f)
                quadTo(112.2f, 800f, 96.1f, 783.9f)
                quadTo(80f, 767.8f, 80f, 744f)
                lineTo(80f, 216f)
                quadTo(80f, 192.2f, 96.1f, 176.1f)
                quadTo(112.2f, 160f, 136f, 160f)
                lineTo(179f, 160f)
                quadTo(202.8f, 160f, 218.9f, 176.1f)
                quadTo(235f, 192.2f, 235f, 216f)
                lineTo(235f, 744f)
                quadTo(235f, 767.8f, 218.9f, 783.9f)
                quadTo(202.8f, 800f, 179f, 800f)
                lineTo(136f, 800f)
                close()
                moveTo(781f, 800f)
                quadTo(757.2f, 800f, 741.1f, 783.9f)
                quadTo(725f, 767.8f, 725f, 744f)
                lineTo(725f, 216f)
                quadTo(725f, 192.2f, 741.1f, 176.1f)
                quadTo(757.2f, 160f, 781f, 160f)
                lineTo(824f, 160f)
                quadTo(847.8f, 160f, 863.9f, 176.1f)
                quadTo(880f, 192.2f, 880f, 216f)
                lineTo(880f, 744f)
                quadTo(880f, 776f, 863.9f, 788f)
                quadTo(847.8f, 800f, 824f, 800f)
                lineTo(781f, 800f)
                close()
            }
        }.build()
        return _CalendarViewWeek!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewWeek: ImageVector? = null
