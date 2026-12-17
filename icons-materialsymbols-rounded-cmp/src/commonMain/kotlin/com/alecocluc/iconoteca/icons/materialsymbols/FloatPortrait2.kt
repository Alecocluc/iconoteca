package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FloatPortrait2: ImageVector
    get() {
        if (_FloatPortrait2 != null) {
            return _FloatPortrait2!!
        }
        _FloatPortrait2 = ImageVector.Builder(
            name = "FloatPortrait2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 430f)
                lineTo(520f, 430f)
                quadTo(532.75f, 430f, 541.38f, 421.37f)
                quadTo(550f, 412.75f, 550f, 400f)
                lineTo(550f, 230f)
                quadTo(550f, 217.25f, 541.38f, 208.62f)
                quadTo(532.75f, 200f, 520f, 200f)
                lineTo(310f, 200f)
                quadTo(297.25f, 200f, 288.63f, 208.62f)
                quadTo(280f, 217.25f, 280f, 230f)
                lineTo(280f, 400f)
                quadTo(280f, 412.75f, 288.63f, 421.37f)
                quadTo(297.25f, 430f, 310f, 430f)
                close()
                moveTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(740f, 140f)
                close()
            }
        }.build()
        return _FloatPortrait2!!
    }

@Suppress("ObjectPropertyName")
private var _FloatPortrait2: ImageVector? = null
