package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Toc: ImageVector
    get() {
        if (_Toc != null) {
            return _Toc!!
        }
        _Toc = ImageVector.Builder(
            name = "Toc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 680f)
                lineTo(120f, 620f)
                lineTo(670f, 620f)
                lineTo(670f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(670f, 450f)
                lineTo(670f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(120f, 340f)
                lineTo(120f, 280f)
                lineTo(670f, 280f)
                lineTo(670f, 340f)
                lineTo(120f, 340f)
                close()
                moveTo(809.5f, 680f)
                quadTo(797f, 680f, 788.5f, 671.37f)
                quadTo(780f, 662.75f, 780f, 650f)
                quadTo(780f, 638f, 788.63f, 629f)
                quadTo(797.25f, 620f, 810f, 620f)
                quadTo(822f, 620f, 831f, 629f)
                quadTo(840f, 638f, 840f, 650.5f)
                quadTo(840f, 663f, 831f, 671.5f)
                quadTo(822f, 680f, 809.5f, 680f)
                close()
                moveTo(809.5f, 510f)
                quadTo(797f, 510f, 788.5f, 501.37f)
                quadTo(780f, 492.75f, 780f, 480f)
                quadTo(780f, 468f, 788.63f, 459f)
                quadTo(797.25f, 450f, 810f, 450f)
                quadTo(822f, 450f, 831f, 459f)
                quadTo(840f, 468f, 840f, 480.5f)
                quadTo(840f, 493f, 831f, 501.5f)
                quadTo(822f, 510f, 809.5f, 510f)
                close()
                moveTo(809.5f, 340f)
                quadTo(797f, 340f, 788.5f, 331.37f)
                quadTo(780f, 322.75f, 780f, 310f)
                quadTo(780f, 298f, 788.63f, 289f)
                quadTo(797.25f, 280f, 810f, 280f)
                quadTo(822f, 280f, 831f, 289f)
                quadTo(840f, 298f, 840f, 310.5f)
                quadTo(840f, 323f, 831f, 331.5f)
                quadTo(822f, 340f, 809.5f, 340f)
                close()
            }
        }.build()
        return _Toc!!
    }

@Suppress("ObjectPropertyName")
private var _Toc: ImageVector? = null
