package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SplitscreenLandscape: ImageVector
    get() {
        if (_SplitscreenLandscape != null) {
            return _SplitscreenLandscape!!
        }
        _SplitscreenLandscape = ImageVector.Builder(
            name = "SplitscreenLandscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(540f, 680f)
                lineTo(730f, 680f)
                quadTo(742.75f, 680f, 751.38f, 671.37f)
                quadTo(760f, 662.75f, 760f, 650f)
                lineTo(760f, 310f)
                quadTo(760f, 297.25f, 751.38f, 288.62f)
                quadTo(742.75f, 280f, 730f, 280f)
                lineTo(540f, 280f)
                quadTo(527.25f, 280f, 518.63f, 288.62f)
                quadTo(510f, 297.25f, 510f, 310f)
                lineTo(510f, 650f)
                quadTo(510f, 662.75f, 518.63f, 671.37f)
                quadTo(527.25f, 680f, 540f, 680f)
                close()
                moveTo(230f, 680f)
                lineTo(420f, 680f)
                quadTo(432.75f, 680f, 441.38f, 671.37f)
                quadTo(450f, 662.75f, 450f, 650f)
                lineTo(450f, 310f)
                quadTo(450f, 297.25f, 441.38f, 288.62f)
                quadTo(432.75f, 280f, 420f, 280f)
                lineTo(230f, 280f)
                quadTo(217.25f, 280f, 208.63f, 288.62f)
                quadTo(200f, 297.25f, 200f, 310f)
                lineTo(200f, 650f)
                quadTo(200f, 662.75f, 208.63f, 671.37f)
                quadTo(217.25f, 680f, 230f, 680f)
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
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
            }
        }.build()
        return _SplitscreenLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenLandscape: ImageVector? = null
