package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChatBubbleOff: ImageVector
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
                moveTo(819f, 720f)
                lineTo(178f, 80f)
                lineTo(820f, 80f)
                quadTo(843f, 80f, 861.5f, 98.5f)
                quadTo(880f, 117f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 683f, 862.5f, 701.5f)
                quadTo(845f, 720f, 819f, 720f)
                close()
                moveTo(860f, 932f)
                lineTo(648f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                lineTo(80f, 151f)
                lineTo(56f, 128f)
                lineTo(97f, 84f)
                lineTo(903f, 890f)
                lineTo(860f, 932f)
                close()
            }
        }.build()
        return _ChatBubbleOff!!
    }

@Suppress("ObjectPropertyName")
private var _ChatBubbleOff: ImageVector? = null
