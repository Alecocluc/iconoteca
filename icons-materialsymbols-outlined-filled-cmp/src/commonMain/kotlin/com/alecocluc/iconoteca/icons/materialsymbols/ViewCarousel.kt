package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewCarousel: ImageVector
    get() {
        if (_ViewCarousel != null) {
            return _ViewCarousel!!
        }
        _ViewCarousel = ImageVector.Builder(
            name = "ViewCarousel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 605f)
                lineTo(80f, 355f)
                quadTo(80f, 326f, 100.5f, 305.5f)
                quadTo(121f, 285f, 150f, 285f)
                quadTo(179f, 285f, 199.5f, 305.5f)
                quadTo(220f, 326f, 220f, 355f)
                lineTo(220f, 605f)
                quadTo(220f, 634f, 199.5f, 654.5f)
                quadTo(179f, 675f, 150f, 675f)
                quadTo(121f, 675f, 100.5f, 654.5f)
                quadTo(80f, 634f, 80f, 605f)
                close()
                moveTo(340f, 760f)
                quadTo(316f, 760f, 298f, 742f)
                quadTo(280f, 724f, 280f, 700f)
                lineTo(280f, 260f)
                quadTo(280f, 236f, 298f, 218f)
                quadTo(316f, 200f, 340f, 200f)
                lineTo(620f, 200f)
                quadTo(644f, 200f, 662f, 218f)
                quadTo(680f, 236f, 680f, 260f)
                lineTo(680f, 700f)
                quadTo(680f, 724f, 662f, 742f)
                quadTo(644f, 760f, 620f, 760f)
                lineTo(340f, 760f)
                close()
                moveTo(740f, 605f)
                lineTo(740f, 355f)
                quadTo(740f, 326f, 760.5f, 305.5f)
                quadTo(781f, 285f, 810f, 285f)
                quadTo(839f, 285f, 859.5f, 305.5f)
                quadTo(880f, 326f, 880f, 355f)
                lineTo(880f, 605f)
                quadTo(880f, 634f, 859.5f, 654.5f)
                quadTo(839f, 675f, 810f, 675f)
                quadTo(781f, 675f, 760.5f, 654.5f)
                quadTo(740f, 634f, 740f, 605f)
                close()
            }
        }.build()
        return _ViewCarousel!!
    }

@Suppress("ObjectPropertyName")
private var _ViewCarousel: ImageVector? = null
