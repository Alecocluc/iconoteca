package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AutoStories: ImageVector
    get() {
        if (_AutoStories != null) {
            return _AutoStories!!
        }
        _AutoStories = ImageVector.Builder(
            name = "AutoStories",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 800f)
                quadTo(432f, 762f, 376f, 741f)
                quadTo(320f, 720f, 260f, 720f)
                quadTo(200f, 720f, 144f, 740.5f)
                quadTo(88f, 761f, 40f, 796f)
                lineTo(40f, 221f)
                quadTo(90f, 191f, 145.5f, 175.5f)
                quadTo(201f, 160f, 260f, 160f)
                quadTo(318f, 160f, 374f, 175f)
                quadTo(430f, 190f, 480f, 220f)
                lineTo(480f, 726f)
                quadTo(530f, 694f, 585.5f, 677f)
                quadTo(641f, 660f, 700f, 660f)
                quadTo(742f, 660f, 782.5f, 668f)
                quadTo(823f, 676f, 860f, 696f)
                lineTo(860f, 191f)
                quadTo(876f, 197f, 891f, 204.5f)
                quadTo(906f, 212f, 920f, 221f)
                lineTo(920f, 796f)
                quadTo(872f, 761f, 816f, 740.5f)
                quadTo(760f, 720f, 700f, 720f)
                quadTo(640f, 720f, 584f, 741f)
                quadTo(528f, 762f, 480f, 800f)
                close()
                moveTo(540f, 633f)
                lineTo(540f, 280f)
                lineTo(800f, 20f)
                lineTo(800f, 407f)
                lineTo(540f, 633f)
                close()
            }
        }.build()
        return _AutoStories!!
    }

@Suppress("ObjectPropertyName")
private var _AutoStories: ImageVector? = null
