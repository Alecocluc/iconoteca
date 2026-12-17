package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewCarousel: ImageVector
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
                moveTo(80f, 675f)
                lineTo(80f, 285f)
                lineTo(220f, 285f)
                lineTo(220f, 675f)
                lineTo(80f, 675f)
                close()
                moveTo(280f, 760f)
                lineTo(280f, 200f)
                lineTo(680f, 200f)
                lineTo(680f, 760f)
                lineTo(280f, 760f)
                close()
                moveTo(740f, 675f)
                lineTo(740f, 285f)
                lineTo(880f, 285f)
                lineTo(880f, 675f)
                lineTo(740f, 675f)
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
