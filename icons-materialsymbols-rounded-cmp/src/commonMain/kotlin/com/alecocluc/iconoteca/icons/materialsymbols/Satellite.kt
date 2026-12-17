package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Satellite: ImageVector
    get() {
        if (_Satellite != null) {
            return _Satellite!!
        }
        _Satellite = ImageVector.Builder(
            name = "Satellite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 462f)
                quadTo(333f, 462f, 397.5f, 397.25f)
                quadTo(462f, 332.5f, 462f, 240f)
                lineTo(408f, 240f)
                quadTo(408f, 310f, 359.16f, 359f)
                quadTo(310.33f, 408f, 240f, 408f)
                lineTo(240f, 462f)
                close()
                moveTo(240f, 331f)
                quadTo(279f, 331f, 307f, 304.31f)
                quadTo(335f, 277.62f, 335f, 240f)
                lineTo(240f, 240f)
                lineTo(240f, 331f)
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
            }
        }.build()
        return _Satellite!!
    }

@Suppress("ObjectPropertyName")
private var _Satellite: ImageVector? = null
