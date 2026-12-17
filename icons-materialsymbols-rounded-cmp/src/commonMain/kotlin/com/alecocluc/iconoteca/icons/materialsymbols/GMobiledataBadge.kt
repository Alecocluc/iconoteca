package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GMobiledataBadge: ImageVector
    get() {
        if (_GMobiledataBadge != null) {
            return _GMobiledataBadge!!
        }
        _GMobiledataBadge = ImageVector.Builder(
            name = "GMobiledataBadge",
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
                moveTo(380f, 680f)
                lineTo(581f, 680f)
                quadTo(606f, 680f, 623f, 662.37f)
                quadTo(640f, 644.75f, 640f, 620f)
                lineTo(640f, 478f)
                quadTo(640f, 465.25f, 631.38f, 456.62f)
                quadTo(622.75f, 448f, 610f, 448f)
                lineTo(543f, 448f)
                quadTo(530.25f, 448f, 521.63f, 456.68f)
                quadTo(513f, 465.35f, 513f, 478.18f)
                quadTo(513f, 491f, 521.63f, 499.5f)
                quadTo(530.25f, 508f, 543f, 508f)
                lineTo(581f, 508f)
                lineTo(581f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 340f)
                lineTo(640f, 340f)
                quadTo(637f, 316f, 620.55f, 298f)
                quadTo(604.1f, 280f, 581f, 280f)
                lineTo(380f, 280f)
                quadTo(355.25f, 280f, 337.63f, 297.62f)
                quadTo(320f, 315.25f, 320f, 340f)
                lineTo(320f, 620f)
                quadTo(320f, 644.75f, 337.63f, 662.37f)
                quadTo(355.25f, 680f, 380f, 680f)
                close()
            }
        }.build()
        return _GMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _GMobiledataBadge: ImageVector? = null
