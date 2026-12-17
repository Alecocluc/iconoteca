package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PositionBottomRight: ImageVector
    get() {
        if (_PositionBottomRight != null) {
            return _PositionBottomRight!!
        }
        _PositionBottomRight = ImageVector.Builder(
            name = "PositionBottomRight",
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
                moveTo(415f, 673f)
                lineTo(685f, 673f)
                quadTo(704f, 673f, 717f, 660f)
                quadTo(730f, 647f, 730f, 628f)
                quadTo(730f, 609f, 717f, 596f)
                quadTo(704f, 583f, 685f, 583f)
                lineTo(415f, 583f)
                quadTo(396f, 583f, 383f, 596f)
                quadTo(370f, 609f, 370f, 628f)
                quadTo(370f, 647f, 383f, 660f)
                quadTo(396f, 673f, 415f, 673f)
                close()
            }
        }.build()
        return _PositionBottomRight!!
    }

@Suppress("ObjectPropertyName")
private var _PositionBottomRight: ImageVector? = null
