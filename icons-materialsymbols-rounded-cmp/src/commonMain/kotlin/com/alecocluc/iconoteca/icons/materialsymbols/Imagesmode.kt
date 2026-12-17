package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Imagesmode: ImageVector
    get() {
        if (_Imagesmode != null) {
            return _Imagesmode!!
        }
        _Imagesmode = ImageVector.Builder(
            name = "Imagesmode",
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
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(266f, 683f)
                lineTo(695f, 683f)
                quadTo(703.5f, 683f, 707.75f, 675f)
                quadTo(712f, 667f, 707f, 659f)
                lineTo(590f, 503f)
                quadTo(585f, 497f, 578f, 497f)
                quadTo(571f, 497f, 566f, 503f)
                lineTo(446f, 658f)
                lineTo(365f, 547f)
                quadTo(360f, 541f, 353f, 541f)
                quadTo(346f, 541f, 341f, 547f)
                lineTo(255f, 659f)
                quadTo(249f, 667f, 253.25f, 675f)
                quadTo(257.5f, 683f, 266f, 683f)
                close()
                moveTo(375.5f, 375.38f)
                quadTo(390f, 360.76f, 390f, 339.88f)
                quadTo(390f, 319f, 375.38f, 304.5f)
                quadTo(360.76f, 290f, 339.88f, 290f)
                quadTo(319f, 290f, 304.5f, 304.62f)
                quadTo(290f, 319.24f, 290f, 340.12f)
                quadTo(290f, 361f, 304.62f, 375.5f)
                quadTo(319.24f, 390f, 340.12f, 390f)
                quadTo(361f, 390f, 375.5f, 375.38f)
                close()
            }
        }.build()
        return _Imagesmode!!
    }

@Suppress("ObjectPropertyName")
private var _Imagesmode: ImageVector? = null
