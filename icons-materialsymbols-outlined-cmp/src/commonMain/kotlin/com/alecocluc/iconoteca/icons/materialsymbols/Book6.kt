package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Book6: ImageVector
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
                quadTo(214.5f, 700f, 197.25f, 717.5f)
                quadTo(180f, 735f, 180f, 760f)
                quadTo(180f, 785f, 197.25f, 802.5f)
                quadTo(214.5f, 820f, 240f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(240f, 640f)
                lineTo(600f, 640f)
                lineTo(600f, 140f)
                lineTo(240f, 140f)
                quadTo(214f, 140f, 197f, 157.25f)
                quadTo(180f, 174.5f, 180f, 200f)
                lineTo(180f, 657f)
                quadTo(193f, 649f, 207.88f, 644.5f)
                quadTo(222.77f, 640f, 240f, 640f)
                close()
                moveTo(260f, 540f)
                lineTo(309f, 540f)
                lineTo(334f, 469f)
                lineTo(447f, 469f)
                lineTo(472f, 540f)
                lineTo(521f, 540f)
                lineTo(415.32f, 260f)
                lineTo(365f, 260f)
                lineTo(260f, 540f)
                close()
                moveTo(348f, 428f)
                lineTo(389.49f, 312f)
                lineTo(391.51f, 312f)
                lineTo(433f, 428f)
                lineTo(348f, 428f)
                close()
                moveTo(180f, 657f)
                lineTo(180f, 140f)
                lineTo(180f, 657f)
                close()
            }
        }.build()
        return _Book6!!
    }

@Suppress("ObjectPropertyName")
private var _Book6: ImageVector? = null
