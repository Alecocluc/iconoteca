package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Book6: ImageVector
    get() {
        if (_Book6 != null) {
            return _Book6!!
        }
        _Book6 = ImageVector.Builder(
            name = "Book6",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 880f)
                quadTo(190f, 880f, 155f, 845f)
                quadTo(120f, 810f, 120f, 760f)
                lineTo(120f, 200f)
                quadTo(120f, 150f, 155f, 115f)
                quadTo(190f, 80f, 240f, 80f)
                lineTo(660f, 80f)
                lineTo(660f, 700f)
                lineTo(240f, 700f)
                quadTo(215f, 700f, 197.5f, 717.5f)
                quadTo(180f, 735f, 180f, 760f)
                quadTo(180f, 785f, 197.5f, 802.5f)
                quadTo(215f, 820f, 240f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(260f, 540f)
                lineTo(309f, 540f)
                lineTo(334f, 469f)
                lineTo(447f, 469f)
                lineTo(472f, 540f)
                lineTo(521f, 540f)
                lineTo(415f, 260f)
                lineTo(365f, 260f)
                lineTo(260f, 540f)
                close()
                moveTo(348f, 428f)
                lineTo(389f, 312f)
                lineTo(392f, 312f)
                lineTo(433f, 428f)
                lineTo(348f, 428f)
                close()
            }
        }.build()
        return _Book6!!
    }

@Suppress("ObjectPropertyName")
private var _Book6: ImageVector? = null
