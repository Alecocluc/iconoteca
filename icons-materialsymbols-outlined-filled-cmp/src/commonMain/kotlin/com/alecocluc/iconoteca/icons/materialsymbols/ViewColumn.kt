package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewColumn: ImageVector
    get() {
        if (_ViewColumn != null) {
            return _ViewColumn!!
        }
        _ViewColumn = ImageVector.Builder(
            name = "ViewColumn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 760f)
                quadTo(156f, 760f, 138f, 742f)
                quadTo(120f, 724f, 120f, 700f)
                lineTo(120f, 260f)
                quadTo(120f, 236f, 138f, 218f)
                quadTo(156f, 200f, 180f, 200f)
                lineTo(280f, 200f)
                quadTo(304f, 200f, 322f, 218f)
                quadTo(340f, 236f, 340f, 260f)
                lineTo(340f, 700f)
                quadTo(340f, 724f, 322f, 742f)
                quadTo(304f, 760f, 280f, 760f)
                lineTo(180f, 760f)
                close()
                moveTo(430f, 760f)
                quadTo(406f, 760f, 388f, 742f)
                quadTo(370f, 724f, 370f, 700f)
                lineTo(370f, 260f)
                quadTo(370f, 236f, 388f, 218f)
                quadTo(406f, 200f, 430f, 200f)
                lineTo(530f, 200f)
                quadTo(554f, 200f, 572f, 218f)
                quadTo(590f, 236f, 590f, 260f)
                lineTo(590f, 700f)
                quadTo(590f, 724f, 572f, 742f)
                quadTo(554f, 760f, 530f, 760f)
                lineTo(430f, 760f)
                close()
                moveTo(680f, 760f)
                quadTo(656f, 760f, 638f, 742f)
                quadTo(620f, 724f, 620f, 700f)
                lineTo(620f, 260f)
                quadTo(620f, 236f, 638f, 218f)
                quadTo(656f, 200f, 680f, 200f)
                lineTo(780f, 200f)
                quadTo(804f, 200f, 822f, 218f)
                quadTo(840f, 236f, 840f, 260f)
                lineTo(840f, 700f)
                quadTo(840f, 724f, 822f, 742f)
                quadTo(804f, 760f, 780f, 760f)
                lineTo(680f, 760f)
                close()
            }
        }.build()
        return _ViewColumn!!
    }

@Suppress("ObjectPropertyName")
private var _ViewColumn: ImageVector? = null
