package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Redo: ImageVector
    get() {
        if (_Redo != null) {
            return _Redo!!
        }
        _Redo = ImageVector.Builder(
            name = "Redo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(686f, 376f)
                lineTo(391f, 376f)
                quadTo(321f, 376f, 270.5f, 422.5f)
                quadTo(220f, 469f, 220f, 538f)
                quadTo(220f, 607f, 270.5f, 653.5f)
                quadTo(321f, 700f, 391f, 700f)
                lineTo(671f, 700f)
                quadTo(684f, 700f, 692.5f, 708.5f)
                quadTo(701f, 717f, 701f, 730f)
                quadTo(701f, 743f, 692.5f, 751.5f)
                quadTo(684f, 760f, 671f, 760f)
                lineTo(392f, 760f)
                quadTo(297f, 760f, 228.5f, 696f)
                quadTo(160f, 632f, 160f, 538f)
                quadTo(160f, 444f, 228.5f, 380f)
                quadTo(297f, 316f, 392f, 316f)
                lineTo(686f, 316f)
                lineTo(593f, 223f)
                quadTo(584f, 214f, 584f, 202f)
                quadTo(584f, 190f, 593f, 181f)
                quadTo(602f, 172f, 614f, 172f)
                quadTo(626f, 172f, 635f, 181f)
                lineTo(779f, 325f)
                quadTo(784f, 330f, 786f, 335f)
                quadTo(788f, 340f, 788f, 346f)
                quadTo(788f, 352f, 786f, 357f)
                quadTo(784f, 362f, 779f, 367f)
                lineTo(635f, 511f)
                quadTo(626f, 520f, 614f, 520f)
                quadTo(602f, 520f, 593f, 511f)
                quadTo(584f, 502f, 584f, 490f)
                quadTo(584f, 478f, 593f, 469f)
                lineTo(686f, 376f)
                close()
            }
        }.build()
        return _Redo!!
    }

@Suppress("ObjectPropertyName")
private var _Redo: ImageVector? = null
