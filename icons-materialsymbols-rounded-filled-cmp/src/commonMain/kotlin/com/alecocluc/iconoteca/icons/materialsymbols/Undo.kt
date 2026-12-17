package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Undo: ImageVector
    get() {
        if (_Undo != null) {
            return _Undo!!
        }
        _Undo = ImageVector.Builder(
            name = "Undo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(289f, 760f)
                quadTo(276f, 760f, 267.5f, 751.5f)
                quadTo(259f, 743f, 259f, 730f)
                quadTo(259f, 717f, 267.5f, 708.5f)
                quadTo(276f, 700f, 289f, 700f)
                lineTo(569f, 700f)
                quadTo(639f, 700f, 689.5f, 653.5f)
                quadTo(740f, 607f, 740f, 538f)
                quadTo(740f, 469f, 689.5f, 422.5f)
                quadTo(639f, 376f, 569f, 376f)
                lineTo(274f, 376f)
                lineTo(367f, 469f)
                quadTo(376f, 478f, 376f, 490f)
                quadTo(376f, 502f, 367f, 511f)
                quadTo(358f, 520f, 346f, 520f)
                quadTo(334f, 520f, 325f, 511f)
                lineTo(181f, 367f)
                quadTo(176f, 362f, 174f, 357f)
                quadTo(172f, 352f, 172f, 346f)
                quadTo(172f, 340f, 174f, 335f)
                quadTo(176f, 330f, 181f, 325f)
                lineTo(325f, 181f)
                quadTo(334f, 172f, 346f, 172f)
                quadTo(358f, 172f, 367f, 181f)
                quadTo(376f, 190f, 376f, 202f)
                quadTo(376f, 214f, 367f, 223f)
                lineTo(274f, 316f)
                lineTo(568f, 316f)
                quadTo(663f, 316f, 731.5f, 380f)
                quadTo(800f, 444f, 800f, 538f)
                quadTo(800f, 632f, 731.5f, 696f)
                quadTo(663f, 760f, 568f, 760f)
                lineTo(289f, 760f)
                close()
            }
        }.build()
        return _Undo!!
    }

@Suppress("ObjectPropertyName")
private var _Undo: ImageVector? = null
