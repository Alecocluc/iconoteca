package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Save: ImageVector
    get() {
        if (_Save != null) {
            return _Save!!
        }
        _Save = ImageVector.Builder(
            name = "Save",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 277f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(683f, 120f)
                lineTo(840f, 277f)
                close()
                moveTo(553.5f, 684.5f)
                quadTo(584f, 654f, 584f, 611f)
                quadTo(584f, 568f, 553.5f, 537.5f)
                quadTo(523f, 507f, 480f, 507f)
                quadTo(437f, 507f, 406.5f, 537.5f)
                quadTo(376f, 568f, 376f, 611f)
                quadTo(376f, 654f, 406.5f, 684.5f)
                quadTo(437f, 715f, 480f, 715f)
                quadTo(523f, 715f, 553.5f, 684.5f)
                close()
                moveTo(233f, 376f)
                lineTo(591f, 376f)
                lineTo(591f, 233f)
                lineTo(233f, 233f)
                lineTo(233f, 376f)
                close()
            }
        }.build()
        return _Save!!
    }

@Suppress("ObjectPropertyName")
private var _Save: ImageVector? = null
