package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VpnKeyOff: ImageVector
    get() {
        if (_VpnKeyOff != null) {
            return _VpnKeyOff!!
        }
        _VpnKeyOff = ImageVector.Builder(
            name = "VpnKeyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 877f)
                lineTo(497f, 583f)
                lineTo(491f, 583f)
                quadTo(465f, 643f, 413f, 681.5f)
                quadTo(361f, 720f, 280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 414f, 75f, 355f)
                quadTo(110f, 296f, 177f, 263f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73f, 146.5f)
                quadTo(73f, 134f, 82f, 125f)
                quadTo(91f, 116f, 103.5f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
                moveTo(792f, 707f)
                lineTo(492f, 407f)
                lineTo(860f, 407f)
                quadTo(885f, 407f, 902.5f, 424.5f)
                quadTo(920f, 442f, 920f, 467f)
                lineTo(920f, 493f)
                quadTo(920f, 518f, 902.5f, 535.5f)
                quadTo(885f, 553f, 860f, 553f)
                lineTo(814f, 553f)
                lineTo(814f, 660f)
                quadTo(814f, 675f, 807.5f, 687f)
                quadTo(801f, 699f, 792f, 707f)
                close()
                moveTo(280f, 548f)
                quadTo(309f, 548f, 328.5f, 528.5f)
                quadTo(348f, 509f, 348f, 480f)
                quadTo(348f, 469f, 343.5f, 456f)
                quadTo(339f, 443f, 328f, 432f)
                quadTo(318f, 421f, 304.5f, 416.5f)
                quadTo(291f, 412f, 280f, 412f)
                quadTo(251f, 412f, 231.5f, 431.5f)
                quadTo(212f, 451f, 212f, 480f)
                quadTo(212f, 509f, 231.5f, 528.5f)
                quadTo(251f, 548f, 280f, 548f)
                close()
            }
        }.build()
        return _VpnKeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKeyOff: ImageVector? = null
