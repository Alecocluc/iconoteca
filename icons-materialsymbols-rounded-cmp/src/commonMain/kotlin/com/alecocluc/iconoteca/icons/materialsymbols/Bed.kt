package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Bed: ImageVector
    get() {
        if (_Bed != null) {
            return _Bed!!
        }
        _Bed = ImageVector.Builder(
            name = "Bed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 730f)
                lineTo(80f, 505f)
                quadTo(80f, 480f, 90f, 458f)
                quadTo(100f, 436f, 120f, 422f)
                lineTo(120f, 306f)
                quadTo(120f, 261f, 150.5f, 230.5f)
                quadTo(181f, 200f, 226f, 200f)
                lineTo(406f, 200f)
                quadTo(428f, 200f, 447f, 210f)
                quadTo(466f, 220f, 480f, 237f)
                quadTo(494f, 220f, 512.5f, 210f)
                quadTo(531f, 200f, 553f, 200f)
                lineTo(733f, 200f)
                quadTo(778f, 200f, 809f, 230.5f)
                quadTo(840f, 261f, 840f, 306f)
                lineTo(840f, 422f)
                quadTo(860f, 436f, 870f, 458f)
                quadTo(880f, 480f, 880f, 505f)
                lineTo(880f, 730f)
                quadTo(880f, 743f, 871.5f, 751.5f)
                quadTo(863f, 760f, 850f, 760f)
                quadTo(837f, 760f, 828.5f, 751.5f)
                quadTo(820f, 743f, 820f, 730f)
                lineTo(820f, 680f)
                lineTo(140f, 680f)
                lineTo(140f, 730f)
                quadTo(140f, 743f, 131.5f, 751.5f)
                quadTo(123f, 760f, 110f, 760f)
                quadTo(97f, 760f, 88.5f, 751.5f)
                quadTo(80f, 743f, 80f, 730f)
                close()
                moveTo(510f, 405f)
                lineTo(780f, 405f)
                lineTo(780f, 306f)
                quadTo(780f, 286f, 766.5f, 273f)
                quadTo(753f, 260f, 733f, 260f)
                lineTo(550f, 260f)
                quadTo(533f, 260f, 521.5f, 274f)
                quadTo(510f, 288f, 510f, 306f)
                lineTo(510f, 405f)
                close()
                moveTo(180f, 405f)
                lineTo(450f, 405f)
                lineTo(450f, 306f)
                quadTo(450f, 288f, 438.5f, 274f)
                quadTo(427f, 260f, 410f, 260f)
                lineTo(226f, 260f)
                quadTo(207f, 260f, 193.5f, 273.5f)
                quadTo(180f, 287f, 180f, 306f)
                lineTo(180f, 405f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 505f)
                quadTo(820f, 488f, 808.5f, 476.5f)
                quadTo(797f, 465f, 780f, 465f)
                lineTo(180f, 465f)
                quadTo(163f, 465f, 151.5f, 476.5f)
                quadTo(140f, 488f, 140f, 505f)
                lineTo(140f, 620f)
                close()
                moveTo(820f, 620f)
                lineTo(140f, 620f)
                lineTo(820f, 620f)
                close()
            }
        }.build()
        return _Bed!!
    }

@Suppress("ObjectPropertyName")
private var _Bed: ImageVector? = null
