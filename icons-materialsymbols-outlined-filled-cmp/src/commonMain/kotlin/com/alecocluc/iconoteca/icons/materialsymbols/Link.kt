package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Link: ImageVector
    get() {
        if (_Link != null) {
            return _Link!!
        }
        _Link = ImageVector.Builder(
            name = "Link",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 680f)
                lineTo(280f, 680f)
                quadTo(197f, 680f, 138.5f, 621.5f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 138.5f, 338.5f)
                quadTo(197f, 280f, 280f, 280f)
                lineTo(450f, 280f)
                lineTo(450f, 340f)
                lineTo(280f, 340f)
                quadTo(221.67f, 340f, 180.83f, 380.76f)
                quadTo(140f, 421.53f, 140f, 479.76f)
                quadTo(140f, 538f, 180.83f, 579f)
                quadTo(221.67f, 620f, 280f, 620f)
                lineTo(450f, 620f)
                lineTo(450f, 680f)
                close()
                moveTo(325f, 510f)
                lineTo(325f, 450f)
                lineTo(635f, 450f)
                lineTo(635f, 510f)
                lineTo(325f, 510f)
                close()
                moveTo(510f, 680f)
                lineTo(510f, 620f)
                lineTo(680f, 620f)
                quadTo(738.33f, 620f, 779.17f, 579.24f)
                quadTo(820f, 538.47f, 820f, 480.24f)
                quadTo(820f, 422f, 779.17f, 381f)
                quadTo(738.33f, 340f, 680f, 340f)
                lineTo(510f, 340f)
                lineTo(510f, 280f)
                lineTo(680f, 280f)
                quadTo(763f, 280f, 821.5f, 338.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 821.5f, 621.5f)
                quadTo(763f, 680f, 680f, 680f)
                lineTo(510f, 680f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
