package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Podiatry: ImageVector
    get() {
        if (_Podiatry != null) {
            return _Podiatry!!
        }
        _Podiatry = ImageVector.Builder(
            name = "Podiatry",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(671f, 599f)
                lineTo(878f, 392f)
                lineTo(920f, 434f)
                lineTo(713f, 641f)
                lineTo(671f, 599f)
                close()
                moveTo(30f, 790f)
                lineTo(30f, 675f)
                quadTo(30f, 653f, 42.5f, 635f)
                quadTo(55f, 617f, 76f, 609f)
                quadTo(102f, 599f, 126f, 585.5f)
                quadTo(150f, 572f, 172f, 554f)
                lineTo(219f, 601f)
                quadTo(222f, 606f, 229f, 606f)
                quadTo(236f, 606f, 241f, 601f)
                quadTo(245f, 597f, 244.5f, 590.5f)
                quadTo(244f, 584f, 241f, 579f)
                lineTo(198f, 535f)
                quadTo(208f, 527f, 217f, 517.5f)
                quadTo(226f, 508f, 235f, 497f)
                lineTo(278f, 540f)
                quadTo(281f, 545f, 288f, 545f)
                quadTo(295f, 545f, 300f, 540f)
                quadTo(304f, 536f, 303.5f, 529.5f)
                quadTo(303f, 523f, 300f, 518f)
                lineTo(255f, 473f)
                lineTo(271f, 451f)
                quadTo(279f, 440f, 284f, 426f)
                lineTo(336f, 480f)
                quadTo(339f, 486f, 346f, 485.5f)
                quadTo(353f, 485f, 358f, 480f)
                quadTo(362f, 476f, 362f, 469.5f)
                quadTo(362f, 463f, 359f, 458f)
                lineTo(297f, 397f)
                lineTo(359f, 287f)
                lineTo(566f, 80f)
                lineTo(850f, 364f)
                lineTo(424f, 790f)
                lineTo(30f, 790f)
                close()
            }
        }.build()
        return _Podiatry!!
    }

@Suppress("ObjectPropertyName")
private var _Podiatry: ImageVector? = null
