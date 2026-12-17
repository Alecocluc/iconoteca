package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Ungroup: ImageVector
    get() {
        if (_Ungroup != null) {
            return _Ungroup!!
        }
        _Ungroup = ImageVector.Builder(
            name = "Ungroup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(348f, 654f)
                lineTo(306f, 612f)
                lineTo(488f, 430f)
                lineTo(330f, 430f)
                lineTo(330f, 370f)
                lineTo(590f, 370f)
                lineTo(590f, 630f)
                lineTo(530f, 630f)
                lineTo(530f, 472f)
                lineTo(348f, 654f)
                close()
                moveTo(780f, 480f)
                lineTo(780f, 180f)
                lineTo(480f, 180f)
                lineTo(480f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 480f)
                lineTo(780f, 480f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _Ungroup!!
    }

@Suppress("ObjectPropertyName")
private var _Ungroup: ImageVector? = null
