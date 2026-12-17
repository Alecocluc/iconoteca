package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoveToInbox: ImageVector
    get() {
        if (_MoveToInbox != null) {
            return _MoveToInbox!!
        }
        _MoveToInbox = ImageVector.Builder(
            name = "MoveToInbox",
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
                moveTo(480f, 538f)
                lineTo(327f, 385f)
                lineTo(370f, 342f)
                lineTo(450f, 422f)
                lineTo(450f, 233f)
                lineTo(510f, 233f)
                lineTo(510f, 422f)
                lineTo(590f, 342f)
                lineTo(633f, 385f)
                lineTo(480f, 538f)
                close()
            }
        }.build()
        return _MoveToInbox!!
    }

@Suppress("ObjectPropertyName")
private var _MoveToInbox: ImageVector? = null
