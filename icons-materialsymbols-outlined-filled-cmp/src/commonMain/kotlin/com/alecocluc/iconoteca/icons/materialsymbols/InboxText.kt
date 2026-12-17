package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InboxText: ImageVector
    get() {
        if (_InboxText != null) {
            return _InboxText!!
        }
        _InboxText = ImageVector.Builder(
            name = "InboxText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(554f, 643.5f)
                quadTo(587f, 620f, 610f, 584f)
                lineTo(780f, 584f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 584f)
                lineTo(350f, 584f)
                quadTo(373f, 620f, 406f, 643.5f)
                quadTo(439f, 667f, 480f, 667f)
                quadTo(521f, 667f, 554f, 643.5f)
                close()
                moveTo(277f, 484f)
                lineTo(683f, 484f)
                lineTo(683f, 424f)
                lineTo(277f, 424f)
                lineTo(277f, 484f)
                close()
                moveTo(277f, 340f)
                lineTo(683f, 340f)
                lineTo(683f, 280f)
                lineTo(277f, 280f)
                lineTo(277f, 340f)
                close()
            }
        }.build()
        return _InboxText!!
    }

@Suppress("ObjectPropertyName")
private var _InboxText: ImageVector? = null
