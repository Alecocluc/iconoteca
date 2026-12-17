package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DoneAll: ImageVector
    get() {
        if (_DoneAll != null) {
            return _DoneAll!!
        }
        _DoneAll = ImageVector.Builder(
            name = "DoneAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(91f, 515f)
                quadTo(82f, 506f, 82.5f, 493.5f)
                quadTo(83f, 481f, 92f, 472f)
                quadTo(101f, 463f, 113.5f, 463f)
                quadTo(126f, 463f, 135f, 472f)
                lineTo(294f, 632f)
                lineTo(305f, 643f)
                lineTo(316f, 654f)
                quadTo(325f, 663f, 325f, 675f)
                quadTo(325f, 687f, 316f, 696f)
                lineTo(315f, 697f)
                quadTo(306f, 706f, 294f, 706f)
                quadTo(282f, 706f, 273f, 697f)
                lineTo(91f, 515f)
                close()
                moveTo(464f, 632f)
                lineTo(827f, 269f)
                quadTo(836f, 260f, 848.5f, 260f)
                quadTo(861f, 260f, 870f, 269f)
                quadTo(879f, 278f, 879f, 290.5f)
                quadTo(879f, 303f, 870f, 312f)
                lineTo(485f, 697f)
                quadTo(476f, 706f, 464f, 706f)
                quadTo(452f, 706f, 443f, 697f)
                lineTo(261f, 515f)
                quadTo(252f, 506f, 252.5f, 493.5f)
                quadTo(253f, 481f, 262f, 472f)
                quadTo(271f, 463f, 283.5f, 463f)
                quadTo(296f, 463f, 305f, 472f)
                lineTo(464f, 632f)
                close()
                moveTo(700f, 312f)
                lineTo(485f, 527f)
                quadTo(476f, 536f, 464f, 535.5f)
                quadTo(452f, 535f, 443f, 526f)
                quadTo(434f, 517f, 434f, 504.5f)
                quadTo(434f, 492f, 443f, 483f)
                lineTo(657f, 269f)
                quadTo(666f, 260f, 678.5f, 260f)
                quadTo(691f, 260f, 700f, 269f)
                quadTo(709f, 278f, 709f, 290.5f)
                quadTo(709f, 303f, 700f, 312f)
                close()
            }
        }.build()
        return _DoneAll!!
    }

@Suppress("ObjectPropertyName")
private var _DoneAll: ImageVector? = null
