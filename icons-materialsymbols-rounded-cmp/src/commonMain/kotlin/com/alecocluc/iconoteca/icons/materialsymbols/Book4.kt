package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Book4: ImageVector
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
                moveTo(240f, 880f)
                quadTo(190f, 880f, 155f, 845f)
                quadTo(120f, 810f, 120f, 760f)
                lineTo(120f, 200f)
                quadTo(120f, 150f, 155f, 115f)
                quadTo(190f, 80f, 240f, 80f)
                lineTo(600f, 80f)
                quadTo(624.75f, 80f, 642.38f, 97.62f)
                quadTo(660f, 115.25f, 660f, 140f)
                lineTo(660f, 640f)
                quadTo(660f, 664.75f, 642.38f, 682.37f)
                quadTo(624.75f, 700f, 600f, 700f)
                lineTo(240f, 700f)
                quadTo(214.5f, 700f, 197.25f, 717.5f)
                quadTo(180f, 735f, 180f, 760f)
                quadTo(180f, 785f, 197.25f, 802.5f)
                quadTo(214.5f, 820f, 240f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 190f)
                quadTo(780f, 177.25f, 788.68f, 168.62f)
                quadTo(797.35f, 160f, 810.18f, 160f)
                quadTo(823f, 160f, 831.5f, 168.62f)
                quadTo(840f, 177.25f, 840f, 190f)
                lineTo(840f, 820f)
                quadTo(840f, 844.75f, 822.38f, 862.37f)
                quadTo(804.75f, 880f, 780f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(340f, 640f)
                lineTo(600f, 640f)
                lineTo(600f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 640f)
                close()
                moveTo(280f, 640f)
                lineTo(280f, 140f)
                lineTo(240f, 140f)
                quadTo(214f, 140f, 197f, 157.25f)
                quadTo(180f, 174.5f, 180f, 200f)
                lineTo(180f, 657f)
                quadTo(193f, 649f, 207.88f, 644.5f)
                quadTo(222.77f, 640f, 240f, 640f)
                lineTo(280f, 640f)
                close()
                moveTo(180f, 140f)
                lineTo(180f, 657f)
                lineTo(180f, 140f)
                close()
            }
        }.build()
        return _Book4!!
    }

@Suppress("ObjectPropertyName")
private var _Book4: ImageVector? = null
