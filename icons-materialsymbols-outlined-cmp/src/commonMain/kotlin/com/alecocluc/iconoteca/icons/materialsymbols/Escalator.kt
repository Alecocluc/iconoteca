package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Escalator: ImageVector
    get() {
        if (_Escalator != null) {
            return _Escalator!!
        }
        _Escalator = ImageVector.Builder(
            name = "Escalator",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 710f)
                lineTo(406f, 710f)
                lineTo(606f, 350f)
                lineTo(680f, 350f)
                quadTo(700.83f, 350f, 715.42f, 335f)
                quadTo(730f, 320f, 730f, 299.5f)
                quadTo(730f, 279f, 715.42f, 264.5f)
                quadTo(700.83f, 250f, 680f, 250f)
                lineTo(554f, 250f)
                lineTo(354f, 610f)
                lineTo(280f, 610f)
                quadTo(260f, 610f, 245f, 624.58f)
                quadTo(230f, 639.17f, 230f, 660f)
                quadTo(230f, 680f, 245f, 695f)
                quadTo(260f, 710f, 280f, 710f)
                close()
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
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Escalator!!
    }

@Suppress("ObjectPropertyName")
private var _Escalator: ImageVector? = null
