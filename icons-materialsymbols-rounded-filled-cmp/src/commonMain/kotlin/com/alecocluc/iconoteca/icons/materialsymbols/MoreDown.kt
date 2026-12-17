package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoreDown: ImageVector
    get() {
        if (_MoreDown != null) {
            return _MoreDown!!
        }
        _MoreDown = ImageVector.Builder(
            name = "MoreDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 700f)
                lineTo(610f, 700f)
                quadTo(622.75f, 700f, 631.38f, 708.68f)
                quadTo(640f, 717.35f, 640f, 730.18f)
                quadTo(640f, 743f, 631.38f, 751.5f)
                quadTo(622.75f, 760f, 610f, 760f)
                lineTo(230f, 760f)
                quadTo(217.25f, 760f, 208.63f, 751.37f)
                quadTo(200f, 742.75f, 200f, 730f)
                lineTo(200f, 350f)
                quadTo(200f, 337.25f, 208.68f, 328.62f)
                quadTo(217.35f, 320f, 230.18f, 320f)
                quadTo(243f, 320f, 251.5f, 328.62f)
                quadTo(260f, 337.25f, 260f, 350f)
                lineTo(260f, 700f)
                close()
                moveTo(460f, 500f)
                lineTo(810f, 500f)
                quadTo(822.75f, 500f, 831.38f, 508.68f)
                quadTo(840f, 517.35f, 840f, 530.18f)
                quadTo(840f, 543f, 831.38f, 551.5f)
                quadTo(822.75f, 560f, 810f, 560f)
                lineTo(430f, 560f)
                quadTo(417.25f, 560f, 408.63f, 551.37f)
                quadTo(400f, 542.75f, 400f, 530f)
                lineTo(400f, 150f)
                quadTo(400f, 137.25f, 408.68f, 128.62f)
                quadTo(417.35f, 120f, 430.18f, 120f)
                quadTo(443f, 120f, 451.5f, 128.62f)
                quadTo(460f, 137.25f, 460f, 150f)
                lineTo(460f, 500f)
                close()
            }
        }.build()
        return _MoreDown!!
    }

@Suppress("ObjectPropertyName")
private var _MoreDown: ImageVector? = null
