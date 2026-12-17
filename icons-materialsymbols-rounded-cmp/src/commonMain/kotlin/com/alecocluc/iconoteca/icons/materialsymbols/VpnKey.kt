package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VpnKey: ImageVector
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
                quadTo(358f, 240f, 411.5f, 277.5f)
                quadTo(465f, 315f, 491f, 377f)
                lineTo(860f, 377f)
                quadTo(884.75f, 377f, 902.38f, 394.62f)
                quadTo(920f, 412.25f, 920f, 437f)
                lineTo(920f, 523f)
                quadTo(920f, 547.75f, 902.38f, 565.37f)
                quadTo(884.75f, 583f, 860f, 583f)
                lineTo(814f, 583f)
                lineTo(814f, 660f)
                quadTo(814f, 684.75f, 796.38f, 702.37f)
                quadTo(778.75f, 720f, 754f, 720f)
                lineTo(688f, 720f)
                quadTo(663.25f, 720f, 645.63f, 702.37f)
                quadTo(628f, 684.75f, 628f, 660f)
                lineTo(628f, 583f)
                lineTo(491f, 583f)
                quadTo(465f, 645f, 411.5f, 682.5f)
                quadTo(358f, 720f, 280f, 720f)
                close()
                moveTo(280f, 660f)
                quadTo(351f, 660f, 396.5f, 613f)
                quadTo(442f, 566f, 449.87f, 523f)
                lineTo(692f, 523f)
                lineTo(692f, 660f)
                lineTo(754f, 660f)
                lineTo(754f, 523f)
                lineTo(860f, 523f)
                lineTo(860f, 437f)
                lineTo(450f, 437f)
                quadTo(442f, 394f, 396.5f, 347f)
                quadTo(351f, 300f, 280f, 300f)
                quadTo(205f, 300f, 152.5f, 352.5f)
                quadTo(100f, 405f, 100f, 480f)
                quadTo(100f, 555f, 152.5f, 607.5f)
                quadTo(205f, 660f, 280f, 660f)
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
            }
        }.build()
        return _VpnKey!!
    }

@Suppress("ObjectPropertyName")
private var _VpnKey: ImageVector? = null
