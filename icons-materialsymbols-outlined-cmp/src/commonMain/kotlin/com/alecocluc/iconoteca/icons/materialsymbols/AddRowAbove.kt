package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddRowAbove: ImageVector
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
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 551f)
                lineTo(180f, 551f)
                lineTo(180f, 820f)
                close()
                moveTo(840f, 880f)
                lineTo(120f, 880f)
                lineTo(120f, 160f)
                lineTo(270f, 160f)
                lineTo(270f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 491f)
                lineTo(780f, 491f)
                lineTo(780f, 220f)
                lineTo(690f, 220f)
                lineTo(690f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 880f)
                close()
                moveTo(480f, 491f)
                close()
                moveTo(480f, 551f)
                lineTo(480f, 491f)
                lineTo(480f, 551f)
                close()
                moveTo(480f, 551f)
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
