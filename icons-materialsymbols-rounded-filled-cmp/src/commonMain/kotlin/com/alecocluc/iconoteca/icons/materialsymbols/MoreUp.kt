package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoreUp: ImageVector
    get() {
        if (_MoreUp != null) {
            return _MoreUp!!
        }
        _MoreUp = ImageVector.Builder(
            name = "MoreUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 260f)
                lineTo(350f, 260f)
                quadTo(337.25f, 260f, 328.63f, 251.32f)
                quadTo(320f, 242.65f, 320f, 229.82f)
                quadTo(320f, 217f, 328.63f, 208.5f)
                quadTo(337.25f, 200f, 350f, 200f)
                lineTo(730f, 200f)
                quadTo(742.75f, 200f, 751.38f, 208.62f)
                quadTo(760f, 217.25f, 760f, 230f)
                lineTo(760f, 610f)
                quadTo(760f, 622.75f, 751.32f, 631.37f)
                quadTo(742.65f, 640f, 729.82f, 640f)
                quadTo(717f, 640f, 708.5f, 631.37f)
                quadTo(700f, 622.75f, 700f, 610f)
                lineTo(700f, 260f)
                close()
                moveTo(500f, 460f)
                lineTo(150f, 460f)
                quadTo(137.25f, 460f, 128.63f, 451.32f)
                quadTo(120f, 442.65f, 120f, 429.82f)
                quadTo(120f, 417f, 128.63f, 408.5f)
                quadTo(137.25f, 400f, 150f, 400f)
                lineTo(530f, 400f)
                quadTo(542.75f, 400f, 551.38f, 408.62f)
                quadTo(560f, 417.25f, 560f, 430f)
                lineTo(560f, 810f)
                quadTo(560f, 822.75f, 551.32f, 831.37f)
                quadTo(542.65f, 840f, 529.82f, 840f)
                quadTo(517f, 840f, 508.5f, 831.37f)
                quadTo(500f, 822.75f, 500f, 810f)
                lineTo(500f, 460f)
                close()
            }
        }.build()
        return _MoreUp!!
    }

@Suppress("ObjectPropertyName")
private var _MoreUp: ImageVector? = null
