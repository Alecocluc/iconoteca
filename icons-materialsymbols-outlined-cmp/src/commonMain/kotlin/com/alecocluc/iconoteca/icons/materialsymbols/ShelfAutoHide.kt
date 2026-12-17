package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShelfAutoHide: ImageVector
    get() {
        if (_ShelfAutoHide != null) {
            return _ShelfAutoHide!!
        }
        _ShelfAutoHide = ImageVector.Builder(
            name = "ShelfAutoHide",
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
                moveTo(480f, 680f)
                quadTo(497f, 680f, 508.5f, 668.5f)
                quadTo(520f, 657f, 520f, 640f)
                quadTo(520f, 623f, 508.5f, 611.5f)
                quadTo(497f, 600f, 480f, 600f)
                quadTo(463f, 600f, 451.5f, 611.5f)
                quadTo(440f, 623f, 440f, 640f)
                quadTo(440f, 657f, 451.5f, 668.5f)
                quadTo(463f, 680f, 480f, 680f)
                close()
                moveTo(348.5f, 668.5f)
                quadTo(360f, 657f, 360f, 640f)
                quadTo(360f, 623f, 348.5f, 611.5f)
                quadTo(337f, 600f, 320f, 600f)
                quadTo(303f, 600f, 291.5f, 611.5f)
                quadTo(280f, 623f, 280f, 640f)
                quadTo(280f, 657f, 291.5f, 668.5f)
                quadTo(303f, 680f, 320f, 680f)
                quadTo(337f, 680f, 348.5f, 668.5f)
                close()
                moveTo(640f, 680f)
                quadTo(657f, 680f, 668.5f, 668.5f)
                quadTo(680f, 657f, 680f, 640f)
                quadTo(680f, 623f, 668.5f, 611.5f)
                quadTo(657f, 600f, 640f, 600f)
                quadTo(623f, 600f, 611.5f, 611.5f)
                quadTo(600f, 623f, 600f, 640f)
                quadTo(600f, 657f, 611.5f, 668.5f)
                quadTo(623f, 680f, 640f, 680f)
                close()
            }
        }.build()
        return _ShelfAutoHide!!
    }

@Suppress("ObjectPropertyName")
private var _ShelfAutoHide: ImageVector? = null
