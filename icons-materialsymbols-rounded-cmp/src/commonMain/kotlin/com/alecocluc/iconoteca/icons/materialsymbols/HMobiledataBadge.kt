package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HMobiledataBadge: ImageVector
    get() {
        if (_HMobiledataBadge != null) {
            return _HMobiledataBadge!!
        }
        _HMobiledataBadge = ImageVector.Builder(
            name = "HMobiledataBadge",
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
                moveTo(380f, 510f)
                lineTo(580f, 510f)
                lineTo(580f, 650f)
                quadTo(580f, 662.75f, 588.68f, 671.37f)
                quadTo(597.35f, 680f, 610.18f, 680f)
                quadTo(623f, 680f, 631.5f, 671.37f)
                quadTo(640f, 662.75f, 640f, 650f)
                lineTo(640f, 310f)
                quadTo(640f, 297.25f, 631.32f, 288.62f)
                quadTo(622.65f, 280f, 609.82f, 280f)
                quadTo(597f, 280f, 588.5f, 288.62f)
                quadTo(580f, 297.25f, 580f, 310f)
                lineTo(580f, 450f)
                lineTo(380f, 450f)
                lineTo(380f, 310f)
                quadTo(380f, 297.25f, 371.32f, 288.62f)
                quadTo(362.65f, 280f, 349.82f, 280f)
                quadTo(337f, 280f, 328.5f, 288.62f)
                quadTo(320f, 297.25f, 320f, 310f)
                lineTo(320f, 650f)
                quadTo(320f, 662.75f, 328.68f, 671.37f)
                quadTo(337.35f, 680f, 350.18f, 680f)
                quadTo(363f, 680f, 371.5f, 671.37f)
                quadTo(380f, 662.75f, 380f, 650f)
                lineTo(380f, 510f)
                close()
            }
        }.build()
        return _HMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _HMobiledataBadge: ImageVector? = null
