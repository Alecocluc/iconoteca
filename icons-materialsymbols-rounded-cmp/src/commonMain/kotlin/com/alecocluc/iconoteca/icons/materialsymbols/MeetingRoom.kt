package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MeetingRoom: ImageVector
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
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(212f, 780f)
                lineTo(212f, 150f)
                quadTo(212f, 137.25f, 220.63f, 128.62f)
                quadTo(229.25f, 120f, 242f, 120f)
                lineTo(572f, 120f)
                quadTo(584.75f, 120f, 593.38f, 128.62f)
                quadTo(602f, 137.25f, 602f, 150f)
                lineTo(602f, 165f)
                lineTo(719f, 165f)
                quadTo(731.75f, 165f, 740.38f, 173.62f)
                quadTo(749f, 182.25f, 749f, 195f)
                lineTo(749f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(719f, 840f)
                quadTo(706.25f, 840f, 697.63f, 831.37f)
                quadTo(689f, 822.75f, 689f, 810f)
                lineTo(689f, 225f)
                lineTo(602f, 225f)
                lineTo(602f, 810f)
                quadTo(602f, 822.75f, 593.38f, 831.37f)
                quadTo(584.75f, 840f, 572f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(272f, 180f)
                lineTo(272f, 780f)
                lineTo(272f, 180f)
                close()
                moveTo(479.5f, 451.5f)
                quadTo(468f, 440f, 451f, 440f)
                quadTo(434f, 440f, 422.5f, 451.5f)
                quadTo(411f, 463f, 411f, 480f)
                quadTo(411f, 497f, 422.5f, 508.5f)
                quadTo(434f, 520f, 451f, 520f)
                quadTo(468f, 520f, 479.5f, 508.5f)
                quadTo(491f, 497f, 491f, 480f)
                quadTo(491f, 463f, 479.5f, 451.5f)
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
