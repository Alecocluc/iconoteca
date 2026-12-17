package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MarkChatUnread: ImageVector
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
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(539f, 80f)
                quadTo(552.6f, 80f, 561.8f, 89.5f)
                quadTo(571f, 99f, 569f, 113f)
                quadTo(567f, 124f, 558.5f, 132f)
                quadTo(550f, 140f, 539f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 345f)
                quadTo(820f, 332.25f, 828.68f, 323.62f)
                quadTo(837.35f, 315f, 850.18f, 315f)
                quadTo(863f, 315f, 871.5f, 323.62f)
                quadTo(880f, 332.25f, 880f, 345f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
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
                moveTo(140f, 140f)
                lineTo(140f, 660f)
                lineTo(140f, 140f)
                close()
            }
        }.build()
        return _MarkChatUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatUnread: ImageVector? = null
