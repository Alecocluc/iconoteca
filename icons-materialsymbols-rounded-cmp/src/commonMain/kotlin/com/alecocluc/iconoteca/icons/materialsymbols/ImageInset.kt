package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ImageInset: ImageVector
    get() {
        if (_ImageInset != null) {
            return _ImageInset!!
        }
        _ImageInset = ImageVector.Builder(
            name = "ImageInset",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 680f)
                lineTo(730f, 680f)
                quadTo(742f, 680f, 751f, 671f)
                quadTo(760f, 662f, 760f, 650f)
                lineTo(760f, 310f)
                quadTo(760f, 298f, 751f, 289f)
                quadTo(742f, 280f, 730f, 280f)
                lineTo(230f, 280f)
                quadTo(218f, 280f, 209f, 289f)
                quadTo(200f, 298f, 200f, 310f)
                lineTo(200f, 650f)
                quadTo(200f, 662f, 209f, 671f)
                quadTo(218f, 680f, 230f, 680f)
                close()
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
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(350f, 560f)
                quadTo(341.5f, 560f, 337.25f, 552f)
                quadTo(333f, 544f, 338f, 536f)
                lineTo(393f, 463f)
                quadTo(398f, 457f, 405f, 457f)
                quadTo(412f, 457f, 417f, 463f)
                lineTo(460f, 520f)
                lineTo(523f, 436f)
                quadTo(528f, 430f, 535f, 430f)
                quadTo(542f, 430f, 547f, 436f)
                lineTo(622f, 536f)
                quadTo(627f, 544f, 622.75f, 552f)
                quadTo(618.5f, 560f, 610f, 560f)
                lineTo(350f, 560f)
                close()
            }
        }.build()
        return _ImageInset!!
    }

@Suppress("ObjectPropertyName")
private var _ImageInset: ImageVector? = null
