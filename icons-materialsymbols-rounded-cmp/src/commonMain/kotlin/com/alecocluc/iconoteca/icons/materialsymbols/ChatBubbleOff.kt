package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChatBubbleOff: ImageVector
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
                lineTo(880f, 691f)
                quadTo(880f, 703.75f, 871.43f, 712.37f)
                quadTo(862.85f, 721f, 850.18f, 721f)
                quadTo(839f, 721f, 829.5f, 713.25f)
                quadTo(820f, 705.5f, 820f, 690f)
                lineTo(820f, 140f)
                lineTo(250f, 140f)
                quadTo(235f, 140f, 227.5f, 130.68f)
                quadTo(220f, 121.36f, 220f, 110.18f)
                quadTo(220f, 99f, 227.5f, 89.5f)
                quadTo(235f, 80f, 250f, 80f)
                lineTo(820f, 80f)
                quadTo(843f, 80f, 861.5f, 98.5f)
                quadTo(880f, 117f, 880f, 140f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 151f)
                lineTo(77f, 148f)
                quadTo(68f, 139f, 68f, 127.5f)
                quadTo(68f, 116f, 76.5f, 107f)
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
                moveTo(529f, 430f)
                close()
                moveTo(364f, 435f)
                close()
                moveTo(140f, 211f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(588f, 660f)
                lineTo(140f, 211f)
                close()
            }
        }.build()
        return _ChatBubbleOff!!
    }

@Suppress("ObjectPropertyName")
private var _ChatBubbleOff: ImageVector? = null
