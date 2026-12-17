package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewCarousel: ImageVector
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
                quadTo(80f, 326.12f, 100.59f, 305.56f)
                quadTo(121.18f, 285f, 150.09f, 285f)
                quadTo(179f, 285f, 199.5f, 305.56f)
                quadTo(220f, 326.12f, 220f, 355f)
                lineTo(220f, 605f)
                quadTo(220f, 633.87f, 199.41f, 654.44f)
                quadTo(178.82f, 675f, 149.91f, 675f)
                quadTo(121f, 675f, 100.5f, 654.44f)
                quadTo(80f, 633.87f, 80f, 605f)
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
                quadTo(740f, 326.12f, 760.59f, 305.56f)
                quadTo(781.18f, 285f, 810.09f, 285f)
                quadTo(839f, 285f, 859.5f, 305.56f)
                quadTo(880f, 326.12f, 880f, 355f)
                lineTo(880f, 605f)
                quadTo(880f, 633.87f, 859.41f, 654.44f)
                quadTo(838.82f, 675f, 809.91f, 675f)
                quadTo(781f, 675f, 760.5f, 654.44f)
                quadTo(740f, 633.87f, 740f, 605f)
                close()
                moveTo(340f, 700f)
                lineTo(620f, 700f)
                lineTo(620f, 260f)
                lineTo(340f, 260f)
                lineTo(340f, 700f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ViewCarousel!!
    }

@Suppress("ObjectPropertyName")
private var _ViewCarousel: ImageVector? = null
