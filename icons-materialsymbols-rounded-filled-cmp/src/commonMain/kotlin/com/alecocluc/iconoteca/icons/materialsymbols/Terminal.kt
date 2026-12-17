package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Terminal: ImageVector
    get() {
        if (_Terminal != null) {
            return _Terminal!!
        }
        _Terminal = ImageVector.Builder(
            name = "Terminal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(361f, 522f)
                lineTo(278f, 439f)
                quadTo(269f, 430f, 269.5f, 418f)
                quadTo(270f, 406f, 279f, 397f)
                quadTo(288f, 388f, 300f, 388f)
                quadTo(312f, 388f, 321f, 397f)
                lineTo(425f, 501f)
                quadTo(434f, 510f, 434f, 522f)
                quadTo(434f, 534f, 425f, 543f)
                lineTo(321f, 647f)
                quadTo(312f, 656f, 300f, 656f)
                quadTo(288f, 656f, 279f, 647f)
                quadTo(270f, 638f, 270f, 626f)
                quadTo(270f, 614f, 279f, 605f)
                lineTo(361f, 522f)
                close()
                moveTo(520f, 672f)
                quadTo(507f, 672f, 498.5f, 663.5f)
                quadTo(490f, 655f, 490f, 642f)
                quadTo(490f, 629f, 498.5f, 620.5f)
                quadTo(507f, 612f, 520f, 612f)
                lineTo(680f, 612f)
                quadTo(693f, 612f, 701.5f, 620.5f)
                quadTo(710f, 629f, 710f, 642f)
                quadTo(710f, 655f, 701.5f, 663.5f)
                quadTo(693f, 672f, 680f, 672f)
                lineTo(520f, 672f)
                close()
            }
        }.build()
        return _Terminal!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal: ImageVector? = null
