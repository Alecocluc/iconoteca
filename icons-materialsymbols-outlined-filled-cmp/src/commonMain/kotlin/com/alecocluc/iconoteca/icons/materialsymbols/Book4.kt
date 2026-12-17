package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Book4: ImageVector
    get() {
        if (_Book4 != null) {
            return _Book4!!
        }
        _Book4 = ImageVector.Builder(
            name = "Book4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 640f)
                lineTo(340f, 640f)
                lineTo(340f, 140f)
                lineTo(280f, 140f)
                lineTo(280f, 640f)
                close()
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
            }
        }.build()
        return _Book4!!
    }

@Suppress("ObjectPropertyName")
private var _Book4: ImageVector? = null
