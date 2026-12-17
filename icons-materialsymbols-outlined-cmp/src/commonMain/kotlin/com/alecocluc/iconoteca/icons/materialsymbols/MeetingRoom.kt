package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MeetingRoom: ImageVector
    get() {
        if (_MeetingRoom != null) {
            return _MeetingRoom!!
        }
        _MeetingRoom = ImageVector.Builder(
            name = "MeetingRoom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(212f, 780f)
                lineTo(212f, 120f)
                lineTo(602f, 120f)
                lineTo(602f, 165f)
                lineTo(749f, 165f)
                lineTo(749f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(689f, 840f)
                lineTo(689f, 225f)
                lineTo(602f, 225f)
                lineTo(602f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(272f, 180f)
                lineTo(272f, 780f)
                lineTo(272f, 180f)
                close()
                moveTo(479.5f, 508.5f)
                quadTo(491f, 497f, 491f, 480f)
                quadTo(491f, 463f, 479.5f, 451.5f)
                quadTo(468f, 440f, 451f, 440f)
                quadTo(434f, 440f, 422.5f, 451.5f)
                quadTo(411f, 463f, 411f, 480f)
                quadTo(411f, 497f, 422.5f, 508.5f)
                quadTo(434f, 520f, 451f, 520f)
                quadTo(468f, 520f, 479.5f, 508.5f)
                close()
                moveTo(272f, 780f)
                lineTo(542f, 780f)
                lineTo(542f, 180f)
                lineTo(272f, 180f)
                lineTo(272f, 780f)
                close()
            }
        }.build()
        return _MeetingRoom!!
    }

@Suppress("ObjectPropertyName")
private var _MeetingRoom: ImageVector? = null
