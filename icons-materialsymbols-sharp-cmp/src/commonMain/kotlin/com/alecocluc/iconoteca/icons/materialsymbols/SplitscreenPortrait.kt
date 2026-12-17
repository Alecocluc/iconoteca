package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SplitscreenPortrait: ImageVector
    get() {
        if (_SplitscreenPortrait != null) {
            return _SplitscreenPortrait!!
        }
        _SplitscreenPortrait = ImageVector.Builder(
            name = "SplitscreenPortrait",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 760f)
                lineTo(680f, 760f)
                lineTo(680f, 510f)
                lineTo(280f, 510f)
                lineTo(280f, 760f)
                close()
                moveTo(280f, 450f)
                lineTo(680f, 450f)
                lineTo(680f, 200f)
                lineTo(280f, 200f)
                lineTo(280f, 450f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(740f, 140f)
                close()
            }
        }.build()
        return _SplitscreenPortrait!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenPortrait: ImageVector? = null
