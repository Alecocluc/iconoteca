package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EMobiledataBadge: ImageVector
    get() {
        if (_EMobiledataBadge != null) {
            return _EMobiledataBadge!!
        }
        _EMobiledataBadge = ImageVector.Builder(
            name = "EMobiledataBadge",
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
                moveTo(610f, 680f)
                quadTo(623f, 680f, 631.5f, 671.5f)
                quadTo(640f, 663f, 640f, 650f)
                quadTo(640f, 637f, 631.5f, 628.5f)
                quadTo(623f, 620f, 610f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 510f)
                lineTo(570f, 510f)
                quadTo(583f, 510f, 591.5f, 501.5f)
                quadTo(600f, 493f, 600f, 480f)
                quadTo(600f, 467f, 591.5f, 458.5f)
                quadTo(583f, 450f, 570f, 450f)
                lineTo(380f, 450f)
                lineTo(380f, 340f)
                lineTo(610f, 340f)
                quadTo(623f, 340f, 631.5f, 331.5f)
                quadTo(640f, 323f, 640f, 310f)
                quadTo(640f, 297f, 631.5f, 288.5f)
                quadTo(623f, 280f, 610f, 280f)
                lineTo(350f, 280f)
                quadTo(337f, 280f, 328.5f, 288.5f)
                quadTo(320f, 297f, 320f, 310f)
                lineTo(320f, 650f)
                quadTo(320f, 663f, 328.5f, 671.5f)
                quadTo(337f, 680f, 350f, 680f)
                lineTo(610f, 680f)
                close()
            }
        }.build()
        return _EMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _EMobiledataBadge: ImageVector? = null
