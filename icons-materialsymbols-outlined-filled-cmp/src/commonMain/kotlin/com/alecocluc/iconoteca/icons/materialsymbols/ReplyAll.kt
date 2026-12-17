package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ReplyAll: ImageVector
    get() {
        if (_ReplyAll != null) {
            return _ReplyAll!!
        }
        _ReplyAll = ImageVector.Builder(
            name = "ReplyAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(316f, 672f)
                lineTo(80f, 436f)
                lineTo(316f, 200f)
                lineTo(359f, 243f)
                lineTo(166f, 436f)
                lineTo(359f, 629f)
                lineTo(316f, 672f)
                close()
                moveTo(819f, 760f)
                lineTo(819f, 604f)
                quadTo(819f, 544f, 780f, 505f)
                quadTo(741f, 466f, 681f, 466f)
                lineTo(376f, 466f)
                lineTo(539f, 629f)
                lineTo(496f, 672f)
                lineTo(260f, 436f)
                lineTo(496f, 200f)
                lineTo(539f, 243f)
                lineTo(376f, 406f)
                lineTo(681f, 406f)
                quadTo(766f, 406f, 822.5f, 462.5f)
                quadTo(879f, 519f, 879f, 604f)
                lineTo(879f, 760f)
                lineTo(819f, 760f)
                close()
            }
        }.build()
        return _ReplyAll!!
    }

@Suppress("ObjectPropertyName")
private var _ReplyAll: ImageVector? = null
