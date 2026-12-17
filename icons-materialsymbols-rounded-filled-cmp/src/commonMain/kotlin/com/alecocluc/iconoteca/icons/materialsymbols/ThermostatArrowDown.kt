package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ThermostatArrowDown: ImageVector
    get() {
        if (_ThermostatArrowDown != null) {
            return _ThermostatArrowDown!!
        }
        _ThermostatArrowDown = ImageVector.Builder(
            name = "ThermostatArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167f, 786f)
                quadTo(114f, 733f, 114f, 657f)
                quadTo(114f, 609f, 138f, 566.5f)
                quadTo(162f, 524f, 204f, 498f)
                lineTo(204f, 212f)
                quadTo(204f, 174f, 231f, 147f)
                quadTo(258f, 120f, 296f, 120f)
                quadTo(334f, 120f, 361f, 147f)
                quadTo(388f, 174f, 388f, 212f)
                lineTo(388f, 498f)
                quadTo(430f, 524f, 454f, 566.5f)
                quadTo(478f, 609f, 478f, 657f)
                quadTo(478f, 733f, 425f, 786f)
                quadTo(372f, 839f, 296f, 839f)
                quadTo(220f, 839f, 167f, 786f)
                close()
                moveTo(174f, 657f)
                lineTo(418f, 657f)
                quadTo(418f, 617f, 399f, 585.5f)
                quadTo(380f, 554f, 348f, 540f)
                lineTo(328f, 531f)
                lineTo(328f, 212f)
                quadTo(328f, 198f, 319f, 189f)
                quadTo(310f, 180f, 296f, 180f)
                quadTo(282f, 180f, 273f, 189f)
                quadTo(264f, 198f, 264f, 212f)
                lineTo(264f, 531f)
                lineTo(244f, 540f)
                quadTo(212f, 554f, 193f, 586f)
                quadTo(174f, 618f, 174f, 657f)
                close()
                moveTo(770f, 779f)
                lineTo(683f, 692f)
                quadTo(674f, 683f, 674f, 671f)
                quadTo(674f, 659f, 683f, 650f)
                quadTo(692f, 641f, 704f, 641f)
                quadTo(716f, 641f, 725f, 650f)
                lineTo(761f, 686f)
                lineTo(761f, 190f)
                quadTo(761f, 177f, 769.5f, 169f)
                quadTo(778f, 161f, 791f, 161f)
                quadTo(804f, 161f, 812.5f, 169.5f)
                quadTo(821f, 178f, 821f, 191f)
                lineTo(821f, 687f)
                lineTo(858f, 650f)
                quadTo(867f, 641f, 879f, 641f)
                quadTo(891f, 641f, 900f, 650f)
                quadTo(909f, 659f, 909f, 671f)
                quadTo(909f, 683f, 900f, 692f)
                lineTo(813f, 779f)
                quadTo(804f, 788f, 791.5f, 788f)
                quadTo(779f, 788f, 770f, 779f)
                close()
            }
        }.build()
        return _ThermostatArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThermostatArrowDown: ImageVector? = null
