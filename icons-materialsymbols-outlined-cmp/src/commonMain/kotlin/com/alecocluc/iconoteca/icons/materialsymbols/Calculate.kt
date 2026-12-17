package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Calculate: ImageVector
    get() {
        if (_Calculate != null) {
            return _Calculate!!
        }
        _Calculate = ImageVector.Builder(
            name = "Calculate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(314f, 732f)
                lineTo(364f, 732f)
                lineTo(364f, 644f)
                lineTo(452f, 644f)
                lineTo(452f, 594f)
                lineTo(364f, 594f)
                lineTo(364f, 506f)
                lineTo(314f, 506f)
                lineTo(314f, 594f)
                lineTo(226f, 594f)
                lineTo(226f, 644f)
                lineTo(314f, 644f)
                lineTo(314f, 732f)
                close()
                moveTo(529f, 697f)
                lineTo(730f, 697f)
                lineTo(730f, 648f)
                lineTo(529f, 648f)
                lineTo(529f, 697f)
                close()
                moveTo(529f, 590f)
                lineTo(730f, 590f)
                lineTo(730f, 540f)
                lineTo(529f, 540f)
                lineTo(529f, 590f)
                close()
                moveTo(566f, 427f)
                lineTo(627f, 366f)
                lineTo(688f, 427f)
                lineTo(724f, 391f)
                lineTo(663f, 330f)
                lineTo(724f, 269f)
                lineTo(688f, 233f)
                lineTo(627f, 294f)
                lineTo(566f, 233f)
                lineTo(530f, 269f)
                lineTo(591f, 330f)
                lineTo(530f, 391f)
                lineTo(566f, 427f)
                close()
                moveTo(241f, 355f)
                lineTo(437f, 355f)
                lineTo(437f, 305f)
                lineTo(241f, 305f)
                lineTo(241f, 355f)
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
        return _Calculate!!
    }

@Suppress("ObjectPropertyName")
private var _Calculate: ImageVector? = null
