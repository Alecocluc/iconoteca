package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NoMeetingRoom: ImageVector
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
                lineTo(602f, 120f)
                lineTo(602f, 165f)
                lineTo(749f, 165f)
                lineTo(749f, 641f)
                close()
                moveTo(830f, 893f)
                lineTo(602f, 665f)
                lineTo(602f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(212f, 780f)
                lineTo(212f, 274f)
                lineTo(85f, 148f)
                lineTo(128f, 105f)
                lineTo(873f, 850f)
                lineTo(830f, 893f)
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
