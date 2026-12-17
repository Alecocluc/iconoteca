package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Crossword: ImageVector
    get() {
        if (_Crossword != null) {
            return _Crossword!!
        }
        _Crossword = ImageVector.Builder(
            name = "Crossword",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(386f, 820f)
                lineTo(573f, 820f)
                lineTo(573f, 634f)
                lineTo(386f, 634f)
                lineTo(386f, 820f)
                close()
                moveTo(140f, 574f)
                lineTo(326f, 574f)
                lineTo(326f, 387f)
                lineTo(140f, 387f)
                lineTo(140f, 574f)
                close()
                moveTo(386f, 574f)
                lineTo(573f, 574f)
                lineTo(573f, 387f)
                lineTo(386f, 387f)
                lineTo(386f, 574f)
                close()
                moveTo(633f, 574f)
                lineTo(820f, 574f)
                lineTo(820f, 387f)
                lineTo(633f, 387f)
                lineTo(633f, 574f)
                close()
                moveTo(633f, 327f)
                lineTo(820f, 327f)
                lineTo(820f, 140f)
                lineTo(633f, 140f)
                lineTo(633f, 327f)
                close()
                moveTo(326f, 880f)
                lineTo(326f, 634f)
                lineTo(80f, 634f)
                lineTo(80f, 327f)
                lineTo(573f, 327f)
                lineTo(573f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 634f)
                lineTo(633f, 634f)
                lineTo(633f, 880f)
                lineTo(326f, 880f)
                close()
            }
        }.build()
        return _Crossword!!
    }

@Suppress("ObjectPropertyName")
private var _Crossword: ImageVector? = null
