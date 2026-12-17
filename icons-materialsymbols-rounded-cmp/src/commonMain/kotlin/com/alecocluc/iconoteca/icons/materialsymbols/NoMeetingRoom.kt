package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NoMeetingRoom: ImageVector
    get() {
        if (_NoMeetingRoom != null) {
            return _NoMeetingRoom!!
        }
        _NoMeetingRoom = ImageVector.Builder(
            name = "NoMeetingRoom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(749f, 641f)
                lineTo(689f, 581f)
                lineTo(689f, 225f)
                lineTo(602f, 225f)
                lineTo(602f, 494f)
                lineTo(542f, 434f)
                lineTo(542f, 180f)
                lineTo(288f, 180f)
                lineTo(228f, 120f)
                lineTo(572f, 120f)
                quadTo(585f, 120f, 593.5f, 128.5f)
                quadTo(602f, 137f, 602f, 150f)
                lineTo(602f, 165f)
                lineTo(719f, 165f)
                quadTo(732f, 165f, 740.5f, 173.5f)
                quadTo(749f, 182f, 749f, 195f)
                lineTo(749f, 641f)
                close()
                moveTo(809f, 871f)
                lineTo(602f, 665f)
                lineTo(602f, 810f)
                quadTo(602f, 823f, 593.5f, 831.5f)
                quadTo(585f, 840f, 572f, 840f)
                lineTo(150f, 840f)
                quadTo(137f, 840f, 128.5f, 831.5f)
                quadTo(120f, 823f, 120f, 810f)
                quadTo(120f, 797f, 128.5f, 788.5f)
                quadTo(137f, 780f, 150f, 780f)
                lineTo(212f, 780f)
                lineTo(212f, 274f)
                lineTo(107f, 169f)
                quadTo(98f, 160f, 97.5f, 147.5f)
                quadTo(97f, 135f, 106f, 126f)
                quadTo(115f, 117f, 127.5f, 117f)
                quadTo(140f, 117f, 149f, 126f)
                lineTo(852f, 829f)
                quadTo(861f, 838f, 861f, 850f)
                quadTo(861f, 862f, 852f, 871f)
                quadTo(843f, 880f, 830.5f, 880f)
                quadTo(818f, 880f, 809f, 871f)
                close()
                moveTo(272f, 780f)
                lineTo(542f, 780f)
                lineTo(542f, 604f)
                lineTo(272f, 334f)
                lineTo(272f, 780f)
                close()
                moveTo(415f, 307f)
                close()
                moveTo(407f, 469f)
                close()
            }
        }.build()
        return _NoMeetingRoom!!
    }

@Suppress("ObjectPropertyName")
private var _NoMeetingRoom: ImageVector? = null
