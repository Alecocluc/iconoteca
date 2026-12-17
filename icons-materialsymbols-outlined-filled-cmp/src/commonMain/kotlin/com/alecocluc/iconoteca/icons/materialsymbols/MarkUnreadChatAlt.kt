package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MarkUnreadChatAlt: ImageVector
    get() {
        if (_MarkUnreadChatAlt != null) {
            return _MarkUnreadChatAlt!!
        }
        _MarkUnreadChatAlt = ImageVector.Builder(
            name = "MarkUnreadChatAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(682f, 209f)
                quadTo(650f, 177f, 650f, 131f)
                quadTo(650f, 85f, 682f, 53f)
                quadTo(714f, 21f, 760f, 21f)
                quadTo(806f, 21f, 838f, 53f)
                quadTo(870f, 85f, 870f, 131f)
                quadTo(870f, 177f, 838f, 209f)
                quadTo(806f, 241f, 760f, 241f)
                quadTo(714f, 241f, 682f, 209f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(577f, 80f)
                quadTo(573f, 94f, 571f, 109.5f)
                quadTo(569f, 125f, 570f, 140f)
                quadTo(572f, 168f, 580.5f, 193.5f)
                quadTo(589f, 219f, 605f, 241f)
                lineTo(240f, 241f)
                lineTo(240f, 301f)
                lineTo(675f, 301f)
                quadTo(695f, 311f, 716f, 316f)
                quadTo(737f, 321f, 760f, 321f)
                quadTo(793f, 321f, 823.5f, 310f)
                quadTo(854f, 299f, 880f, 278f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(240f, 431f)
                lineTo(720f, 431f)
                lineTo(720f, 371f)
                lineTo(240f, 371f)
                lineTo(240f, 431f)
                close()
                moveTo(240f, 561f)
                lineTo(553f, 561f)
                lineTo(553f, 501f)
                lineTo(240f, 501f)
                lineTo(240f, 561f)
                close()
            }
        }.build()
        return _MarkUnreadChatAlt!!
    }

@Suppress("ObjectPropertyName")
private var _MarkUnreadChatAlt: ImageVector? = null
