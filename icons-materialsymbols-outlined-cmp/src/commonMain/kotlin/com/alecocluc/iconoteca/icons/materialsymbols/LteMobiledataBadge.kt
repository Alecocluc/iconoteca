package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LteMobiledataBadge: ImageVector
    get() {
        if (_LteMobiledataBadge != null) {
            return _LteMobiledataBadge!!
        }
        _LteMobiledataBadge = ImageVector.Builder(
            name = "LteMobiledataBadge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 840f)
                quadTo(76f, 840f, 58f, 822f)
                quadTo(40f, 804f, 40f, 780f)
                lineTo(40f, 180f)
                quadTo(40f, 156f, 58f, 138f)
                quadTo(76f, 120f, 100f, 120f)
                lineTo(860f, 120f)
                quadTo(884f, 120f, 902f, 138f)
                quadTo(920f, 156f, 920f, 180f)
                lineTo(920f, 780f)
                quadTo(920f, 804f, 902f, 822f)
                quadTo(884f, 840f, 860f, 840f)
                lineTo(100f, 840f)
                close()
                moveTo(100f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 180f)
                lineTo(100f, 180f)
                lineTo(100f, 780f)
                close()
                moveTo(100f, 780f)
                lineTo(100f, 180f)
                lineTo(100f, 780f)
                close()
                moveTo(160f, 640f)
                lineTo(343f, 640f)
                lineTo(343f, 580f)
                lineTo(220f, 580f)
                lineTo(220f, 320f)
                lineTo(160f, 320f)
                lineTo(160f, 640f)
                close()
                moveTo(408f, 640f)
                lineTo(468f, 640f)
                lineTo(468f, 380f)
                lineTo(553f, 380f)
                lineTo(553f, 320f)
                lineTo(323f, 320f)
                lineTo(323f, 380f)
                lineTo(408f, 380f)
                lineTo(408f, 640f)
                close()
                moveTo(617f, 640f)
                lineTo(800f, 640f)
                lineTo(800f, 580f)
                lineTo(677f, 580f)
                lineTo(677f, 510f)
                lineTo(760f, 510f)
                lineTo(760f, 450f)
                lineTo(677f, 450f)
                lineTo(677f, 380f)
                lineTo(800f, 380f)
                lineTo(800f, 320f)
                lineTo(617f, 320f)
                lineTo(617f, 640f)
                close()
            }
        }.build()
        return _LteMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _LteMobiledataBadge: ImageVector? = null
