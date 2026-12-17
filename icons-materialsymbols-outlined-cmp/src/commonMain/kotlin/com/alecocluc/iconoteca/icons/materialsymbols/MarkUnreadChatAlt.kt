package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MarkUnreadChatAlt: ImageVector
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
                moveTo(240f, 561f)
                lineTo(553f, 561f)
                lineTo(553f, 501f)
                lineTo(240f, 501f)
                lineTo(240f, 561f)
                close()
                moveTo(240f, 431f)
                lineTo(720f, 431f)
                lineTo(720f, 371f)
                lineTo(240f, 371f)
                lineTo(240f, 431f)
                close()
                moveTo(240f, 301f)
                lineTo(675f, 301f)
                quadTo(654f, 290f, 636.5f, 275f)
                quadTo(619f, 260f, 605f, 241f)
                lineTo(240f, 241f)
                lineTo(240f, 301f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(577f, 80f)
                quadTo(573f, 94f, 571f, 109.5f)
                quadTo(569f, 125f, 570f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 311f)
                quadTo(836.79f, 306f, 851.4f, 297.5f)
                quadTo(866f, 289f, 880f, 278f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 140f)
                lineTo(140f, 660f)
                lineTo(140f, 140f)
                close()
                moveTo(682f, 208.88f)
                quadTo(650f, 176.76f, 650f, 130.88f)
                quadTo(650f, 85f, 682.12f, 53f)
                quadTo(714.24f, 21f, 760.12f, 21f)
                quadTo(806f, 21f, 838f, 53.12f)
                quadTo(870f, 85.24f, 870f, 131.12f)
                quadTo(870f, 177f, 837.88f, 209f)
                quadTo(805.76f, 241f, 759.88f, 241f)
                quadTo(714f, 241f, 682f, 208.88f)
                close()
            }
        }.build()
        return _MarkUnreadChatAlt!!
    }

@Suppress("ObjectPropertyName")
private var _MarkUnreadChatAlt: ImageVector? = null
