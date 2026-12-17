package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChatBubbleOff: ImageVector
    get() {
        if (_ChatBubbleOff != null) {
            return _ChatBubbleOff!!
        }
        _ChatBubbleOff = ImageVector.Builder(
            name = "ChatBubbleOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 140f)
                lineTo(880f, 709f)
                quadTo(880f, 729f, 861.5f, 736.5f)
                quadTo(843f, 744f, 829f, 730f)
                lineTo(229f, 131f)
                quadTo(215f, 117f, 222.5f, 98.5f)
                quadTo(230f, 80f, 250f, 80f)
                lineTo(820f, 80f)
                quadTo(843f, 80f, 861.5f, 98.5f)
                quadTo(880f, 117f, 880f, 140f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.5f)
                quadTo(80f, 828f, 80f, 808f)
                lineTo(80f, 151f)
                lineTo(77f, 148f)
                quadTo(68f, 139f, 68f, 127.5f)
                quadTo(68f, 116f, 76f, 107f)
                quadTo(85f, 98f, 97.5f, 97.5f)
                quadTo(110f, 97f, 119f, 106f)
                lineTo(882f, 869f)
                quadTo(891f, 878f, 890.5f, 890f)
                quadTo(890f, 902f, 881f, 911f)
                quadTo(872f, 920f, 860f, 920f)
                quadTo(848f, 920f, 839f, 911f)
                lineTo(648f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _ChatBubbleOff!!
    }

@Suppress("ObjectPropertyName")
private var _ChatBubbleOff: ImageVector? = null
