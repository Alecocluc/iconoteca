package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PromptSuggestion: ImageVector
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
                moveTo(607f, 760f)
                lineTo(564f, 717f)
                lineTo(725f, 554f)
                lineTo(295f, 554f)
                quadTo(222f, 554f, 171f, 502f)
                quadTo(120f, 450f, 120f, 377f)
                quadTo(120f, 303f, 171f, 251f)
                quadTo(222f, 199f, 295f, 199f)
                lineTo(304f, 199f)
                lineTo(304f, 259f)
                lineTo(295f, 259f)
                quadTo(247f, 259f, 213.5f, 293.5f)
                quadTo(180f, 328f, 180f, 377f)
                quadTo(180f, 425f, 213.5f, 459.5f)
                quadTo(247f, 494f, 295f, 494f)
                lineTo(725f, 494f)
                lineTo(564f, 331f)
                lineTo(607f, 289f)
                lineTo(840f, 524f)
                lineTo(607f, 760f)
                close()
            }
        }.build()
        return _PromptSuggestion!!
    }

@Suppress("ObjectPropertyName")
private var _PromptSuggestion: ImageVector? = null
