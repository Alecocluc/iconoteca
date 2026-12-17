package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Crossword: ImageVector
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
                moveTo(386f, 634f)
                lineTo(386f, 820f)
                lineTo(573f, 820f)
                lineTo(573f, 634f)
                lineTo(386f, 634f)
                close()
                moveTo(326f, 574f)
                lineTo(326f, 387f)
                lineTo(140f, 387f)
                lineTo(140f, 574f)
                lineTo(326f, 574f)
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
                moveTo(326f, 634f)
                lineTo(140f, 634f)
                quadTo(115.25f, 634f, 97.63f, 616.37f)
                quadTo(80f, 598.75f, 80f, 574f)
                lineTo(80f, 387f)
                quadTo(80f, 362.25f, 97.63f, 344.62f)
                quadTo(115.25f, 327f, 140f, 327f)
                lineTo(573f, 327f)
                lineTo(573f, 140f)
                quadTo(573f, 115.25f, 590.63f, 97.62f)
                quadTo(608.25f, 80f, 633f, 80f)
                lineTo(820f, 80f)
                quadTo(844.75f, 80f, 862.38f, 97.62f)
                quadTo(880f, 115.25f, 880f, 140f)
                lineTo(880f, 574f)
                quadTo(880f, 598.75f, 862.38f, 616.37f)
                quadTo(844.75f, 634f, 820f, 634f)
                lineTo(633f, 634f)
                lineTo(633f, 820f)
                quadTo(633f, 844.75f, 615.38f, 862.37f)
                quadTo(597.75f, 880f, 573f, 880f)
                lineTo(386f, 880f)
                quadTo(361.25f, 880f, 343.63f, 862.37f)
                quadTo(326f, 844.75f, 326f, 820f)
                lineTo(326f, 634f)
                close()
            }
        }.build()
        return _Crossword!!
    }

@Suppress("ObjectPropertyName")
private var _Crossword: ImageVector? = null
