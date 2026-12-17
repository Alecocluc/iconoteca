package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VpnKeyAlert: ImageVector
    get() {
        if (_VpnKeyAlert != null) {
            return _VpnKeyAlert!!
        }
        _VpnKeyAlert = ImageVector.Builder(
            name = "VpnKeyAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(858.5f, 711.32f)
                quadTo(850f, 702.65f, 850f, 689.82f)
                quadTo(850f, 677f, 858.68f, 668.5f)
                quadTo(867.35f, 660f, 880.18f, 660f)
                quadTo(893f, 660f, 901.5f, 668.68f)
                quadTo(910f, 677.35f, 910f, 690.18f)
                quadTo(910f, 703f, 901.32f, 711.5f)
                quadTo(892.65f, 720f, 879.82f, 720f)
                quadTo(867f, 720f, 858.5f, 711.32f)
                close()
                moveTo(850f, 600f)
                lineTo(850f, 377f)
                lineTo(910f, 377f)
                lineTo(910f, 600f)
                lineTo(850f, 600f)
                close()
                moveTo(280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                quadTo(366f, 240f, 426.5f, 289f)
                quadTo(487f, 338f, 510.05f, 407f)
                lineTo(754f, 407f)
                lineTo(754f, 720f)
                lineTo(688f, 720f)
                lineTo(688f, 553f)
                lineTo(510f, 553f)
                quadTo(487f, 622f, 426.5f, 671f)
                quadTo(366f, 720f, 280f, 720f)
                close()
            }
        }.build()
        return _VpnKeyAlert!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKeyAlert: ImageVector? = null
