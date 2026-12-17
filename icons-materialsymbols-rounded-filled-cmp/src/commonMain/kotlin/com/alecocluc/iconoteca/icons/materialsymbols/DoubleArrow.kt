package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DoubleArrow: ImageVector
    get() {
        if (_DoubleArrow != null) {
            return _DoubleArrow!!
        }
        _DoubleArrow = ImageVector.Builder(
            name = "DoubleArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 480f)
                lineTo(277f, 247f)
                quadTo(266f, 233f, 274f, 216.5f)
                quadTo(282f, 200f, 301f, 200f)
                quadTo(308f, 200f, 314f, 203.5f)
                quadTo(320f, 207f, 325f, 212f)
                lineTo(526f, 480f)
                lineTo(325f, 748f)
                quadTo(320f, 753f, 314f, 756.5f)
                quadTo(308f, 760f, 301f, 760f)
                quadTo(283f, 760f, 275f, 744f)
                quadTo(267f, 728f, 278f, 713f)
                lineTo(452f, 480f)
                close()
                moveTo(704f, 480f)
                lineTo(529f, 247f)
                quadTo(518f, 233f, 526f, 216.5f)
                quadTo(534f, 200f, 553f, 200f)
                quadTo(560f, 200f, 566f, 203.5f)
                quadTo(572f, 207f, 577f, 212f)
                lineTo(778f, 480f)
                lineTo(577f, 748f)
                quadTo(572f, 753f, 566f, 756.5f)
                quadTo(560f, 760f, 553f, 760f)
                quadTo(535f, 760f, 527f, 744f)
                quadTo(519f, 728f, 530f, 713f)
                lineTo(704f, 480f)
                close()
            }
        }.build()
        return _DoubleArrow!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleArrow: ImageVector? = null
