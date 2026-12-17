package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FullscreenPortrait: ImageVector
    get() {
        if (_FullscreenPortrait != null) {
            return _FullscreenPortrait!!
        }
        _FullscreenPortrait = ImageVector.Builder(
            name = "FullscreenPortrait",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 760f)
                lineTo(650f, 760f)
                quadTo(663f, 760f, 671.5f, 751.5f)
                quadTo(680f, 743f, 680f, 730f)
                lineTo(680f, 230f)
                quadTo(680f, 217f, 671.5f, 208.5f)
                quadTo(663f, 200f, 650f, 200f)
                lineTo(310f, 200f)
                quadTo(297f, 200f, 288.5f, 208.5f)
                quadTo(280f, 217f, 280f, 230f)
                lineTo(280f, 730f)
                quadTo(280f, 743f, 288.5f, 751.5f)
                quadTo(297f, 760f, 310f, 760f)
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
            }
        }.build()
        return _FullscreenPortrait!!
    }

@Suppress("ObjectPropertyName")
private var _FullscreenPortrait: ImageVector? = null
