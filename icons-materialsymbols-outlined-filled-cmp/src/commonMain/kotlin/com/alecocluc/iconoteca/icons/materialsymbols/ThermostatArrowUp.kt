package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ThermostatArrowUp: ImageVector
    get() {
        if (_ThermostatArrowUp != null) {
            return _ThermostatArrowUp!!
        }
        _ThermostatArrowUp = ImageVector.Builder(
            name = "ThermostatArrowUp",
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
                moveTo(762f, 800f)
                lineTo(762f, 274f)
                lineTo(705f, 331f)
                lineTo(663f, 289f)
                lineTo(792f, 160f)
                lineTo(920f, 289f)
                lineTo(878f, 331f)
                lineTo(822f, 275f)
                lineTo(822f, 800f)
                lineTo(762f, 800f)
                close()
            }
        }.build()
        return _ThermostatArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThermostatArrowUp: ImageVector? = null
