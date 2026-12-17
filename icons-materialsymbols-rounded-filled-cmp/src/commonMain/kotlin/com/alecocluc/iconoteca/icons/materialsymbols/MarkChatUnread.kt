package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MarkChatUnread: ImageVector
    get() {
        if (_MarkChatUnread != null) {
            return _MarkChatUnread!!
        }
        _MarkChatUnread = ImageVector.Builder(
            name = "MarkChatUnread",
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
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.5f)
                quadTo(80f, 828f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(543f, 80f)
                quadTo(556f, 80f, 564.5f, 90f)
                quadTo(573f, 100f, 571f, 113f)
                quadTo(566f, 156f, 581.5f, 197f)
                quadTo(597f, 238f, 629f, 268f)
                quadTo(655f, 293f, 688.5f, 307f)
                quadTo(722f, 321f, 760f, 321f)
                quadTo(783f, 321f, 803.5f, 316f)
                quadTo(824f, 311f, 844f, 301f)
                quadTo(857f, 295f, 868.5f, 301.5f)
                quadTo(880f, 308f, 880f, 321f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _MarkChatUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatUnread: ImageVector? = null
