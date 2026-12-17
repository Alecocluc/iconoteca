package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VpnKeyAlert: ImageVector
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
                moveTo(628f, 720f)
                lineTo(628f, 583f)
                lineTo(491f, 583f)
                quadTo(465f, 645f, 411.5f, 682.5f)
                quadTo(358f, 720f, 280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                quadTo(358f, 240f, 411.5f, 277.5f)
                quadTo(465f, 315f, 491f, 377f)
                lineTo(754f, 377f)
                lineTo(754f, 437f)
                lineTo(450f, 437f)
                quadTo(442f, 394f, 396.5f, 347f)
                quadTo(351f, 300f, 280f, 300f)
                quadTo(205f, 300f, 152.5f, 352.5f)
                quadTo(100f, 405f, 100f, 480f)
                quadTo(100f, 555f, 152.5f, 607.5f)
                quadTo(205f, 660f, 280f, 660f)
                quadTo(351f, 660f, 396.5f, 613f)
                quadTo(442f, 566f, 450f, 523f)
                lineTo(692f, 523f)
                lineTo(692f, 660f)
                lineTo(754f, 660f)
                lineTo(754f, 720f)
                lineTo(628f, 720f)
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
                moveTo(280f, 480f)
                close()
                moveTo(858.5f, 711.5f)
                quadTo(850f, 703f, 850f, 690f)
                quadTo(850f, 677f, 858.5f, 668.5f)
                quadTo(867f, 660f, 880f, 660f)
                quadTo(893f, 660f, 901.5f, 668.5f)
                quadTo(910f, 677f, 910f, 690f)
                quadTo(910f, 703f, 901.5f, 711.5f)
                quadTo(893f, 720f, 880f, 720f)
                quadTo(867f, 720f, 858.5f, 711.5f)
                close()
                moveTo(850f, 600f)
                lineTo(850f, 377f)
                lineTo(910f, 377f)
                lineTo(910f, 600f)
                lineTo(850f, 600f)
                close()
            }
        }.build()
        return _VpnKeyAlert!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKeyAlert: ImageVector? = null
