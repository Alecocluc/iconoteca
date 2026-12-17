package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddRowAbove: ImageVector
    get() {
        if (_AddRowAbove != null) {
            return _AddRowAbove!!
        }
        _AddRowAbove = ImageVector.Builder(
            name = "AddRowAbove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 551f)
                lineTo(840f, 551f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(120f, 491f)
                lineTo(120f, 160f)
                lineTo(272f, 160f)
                quadTo(271f, 167.5f, 270.5f, 174.62f)
                quadTo(270f, 181.75f, 270f, 190f)
                quadTo(270f, 278f, 330.9f, 339f)
                quadTo(391.8f, 400f, 480f, 400f)
                quadTo(568.2f, 400f, 629.1f, 338.5f)
                quadTo(690f, 277f, 690f, 190f)
                quadTo(690f, 181.75f, 689.5f, 174.62f)
                quadTo(689f, 167.5f, 688f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 491f)
                lineTo(120f, 491f)
                close()
                moveTo(450f, 300f)
                lineTo(450f, 220f)
                lineTo(370f, 220f)
                lineTo(370f, 160f)
                lineTo(450f, 160f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 160f)
                lineTo(590f, 160f)
                lineTo(590f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 300f)
                lineTo(450f, 300f)
                close()
            }
        }.build()
        return _AddRowAbove!!
    }

@Suppress("ObjectPropertyName")
private var _AddRowAbove: ImageVector? = null
