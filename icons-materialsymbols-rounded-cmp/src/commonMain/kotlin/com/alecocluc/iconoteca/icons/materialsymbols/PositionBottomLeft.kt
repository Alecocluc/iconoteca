package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PositionBottomLeft: ImageVector
    get() {
        if (_PositionBottomLeft != null) {
            return _PositionBottomLeft!!
        }
        _PositionBottomLeft = ImageVector.Builder(
            name = "PositionBottomLeft",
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
                moveTo(275f, 673f)
                lineTo(545f, 673f)
                quadTo(563.75f, 673f, 576.88f, 659.82f)
                quadTo(590f, 646.65f, 590f, 627.82f)
                quadTo(590f, 609f, 576.88f, 596f)
                quadTo(563.75f, 583f, 545f, 583f)
                lineTo(275f, 583f)
                quadTo(256.25f, 583f, 243.13f, 596.18f)
                quadTo(230f, 609.35f, 230f, 628.18f)
                quadTo(230f, 647f, 243.13f, 660f)
                quadTo(256.25f, 673f, 275f, 673f)
                close()
            }
        }.build()
        return _PositionBottomLeft!!
    }

@Suppress("ObjectPropertyName")
private var _PositionBottomLeft: ImageVector? = null
