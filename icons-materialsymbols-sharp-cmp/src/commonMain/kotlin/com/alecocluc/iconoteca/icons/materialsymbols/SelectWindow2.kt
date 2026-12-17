package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SelectWindow2: ImageVector
    get() {
        if (_SelectWindow2 != null) {
            return _SelectWindow2!!
        }
        _SelectWindow2 = ImageVector.Builder(
            name = "SelectWindow2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 820f)
                lineTo(656f, 820f)
                lineTo(656f, 428f)
                lineTo(140f, 428f)
                lineTo(140f, 820f)
                close()
                moveTo(716f, 592f)
                lineTo(716f, 532f)
                lineTo(820f, 532f)
                lineTo(820f, 140f)
                lineTo(304f, 140f)
                lineTo(304f, 368f)
                lineTo(244f, 368f)
                lineTo(244f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 592f)
                lineTo(716f, 592f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 368f)
                lineTo(716f, 368f)
                lineTo(716f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(562f, 263f)
                close()
                moveTo(398f, 624f)
                close()
            }
        }.build()
        return _SelectWindow2!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindow2: ImageVector? = null
