package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VpnKeyOff: ImageVector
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
                moveTo(813f, 899f)
                lineTo(497f, 583f)
                lineTo(491f, 583f)
                quadTo(465f, 643f, 413f, 681.5f)
                quadTo(361f, 720f, 280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 414f, 75f, 355f)
                quadTo(110f, 296f, 177f, 263f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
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
                moveTo(805f, 720f)
                lineTo(492f, 407f)
                lineTo(920f, 407f)
                lineTo(920f, 553f)
                lineTo(814f, 553f)
                lineTo(814f, 720f)
                lineTo(805f, 720f)
                close()
            }
        }.build()
        return _VpnKeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKeyOff: ImageVector? = null
