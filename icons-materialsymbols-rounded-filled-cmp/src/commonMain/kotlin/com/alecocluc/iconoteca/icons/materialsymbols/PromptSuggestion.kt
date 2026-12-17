package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PromptSuggestion: ImageVector
    get() {
        if (_PromptSuggestion != null) {
            return _PromptSuggestion!!
        }
        _PromptSuggestion = ImageVector.Builder(
            name = "PromptSuggestion",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(725f, 554f)
                lineTo(295f, 554f)
                quadTo(222f, 554f, 171f, 502f)
                quadTo(120f, 450f, 120f, 377f)
                quadTo(120f, 303f, 171f, 251f)
                quadTo(222f, 199f, 295f, 199f)
                quadTo(308f, 199f, 316.5f, 207.5f)
                quadTo(325f, 216f, 325f, 229f)
                quadTo(325f, 242f, 316.5f, 250.5f)
                quadTo(308f, 259f, 295f, 259f)
                quadTo(247f, 259f, 213.5f, 293.5f)
                quadTo(180f, 328f, 180f, 377f)
                quadTo(180f, 425f, 213.5f, 459.5f)
                quadTo(247f, 494f, 295f, 494f)
                lineTo(725f, 494f)
                lineTo(585f, 352f)
                quadTo(576f, 343f, 576.5f, 331f)
                quadTo(577f, 319f, 586f, 310f)
                quadTo(595f, 301f, 607f, 301f)
                quadTo(619f, 301f, 628f, 310f)
                lineTo(819f, 503f)
                quadTo(828f, 512f, 828f, 524f)
                quadTo(828f, 536f, 819f, 545f)
                lineTo(628f, 738f)
                quadTo(619f, 747f, 606.5f, 747f)
                quadTo(594f, 747f, 585f, 738f)
                quadTo(576f, 729f, 576f, 717f)
                quadTo(576f, 705f, 585f, 696f)
                lineTo(725f, 554f)
                close()
            }
        }.build()
        return _PromptSuggestion!!
    }

@Suppress("ObjectPropertyName")
private var _PromptSuggestion: ImageVector? = null
