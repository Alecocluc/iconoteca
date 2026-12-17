package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VpnKey: ImageVector
    get() {
        if (_VpnKey != null) {
            return _VpnKey!!
        }
        _VpnKey = ImageVector.Builder(
            name = "VpnKey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                quadTo(366f, 240f, 426.5f, 289f)
                quadTo(487f, 338f, 510f, 407f)
                lineTo(860f, 407f)
                quadTo(885f, 407f, 902.5f, 424.5f)
                quadTo(920f, 442f, 920f, 467f)
                lineTo(920f, 493f)
                quadTo(920f, 518f, 902.5f, 535.5f)
                quadTo(885f, 553f, 860f, 553f)
                lineTo(814f, 553f)
                lineTo(814f, 660f)
                quadTo(814f, 685f, 796.5f, 702.5f)
                quadTo(779f, 720f, 754f, 720f)
                lineTo(748f, 720f)
                quadTo(723f, 720f, 705.5f, 702.5f)
                quadTo(688f, 685f, 688f, 660f)
                lineTo(688f, 553f)
                lineTo(510f, 553f)
                quadTo(487f, 622f, 426.5f, 671f)
                quadTo(366f, 720f, 280f, 720f)
                close()
                moveTo(280f, 548f)
                quadTo(309f, 548f, 328.5f, 528.5f)
                quadTo(348f, 509f, 348f, 480f)
                quadTo(348f, 451f, 328.5f, 431.5f)
                quadTo(309f, 412f, 280f, 412f)
                quadTo(251f, 412f, 231.5f, 431.5f)
                quadTo(212f, 451f, 212f, 480f)
                quadTo(212f, 509f, 231.5f, 528.5f)
                quadTo(251f, 548f, 280f, 548f)
                close()
            }
        }.build()
        return _VpnKey!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKey: ImageVector? = null
