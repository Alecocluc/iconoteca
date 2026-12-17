package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SelectWindow: ImageVector
    get() {
        if (_SelectWindow != null) {
            return _SelectWindow!!
        }
        _SelectWindow = ImageVector.Builder(
            name = "SelectWindow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 433f)
                quadTo(80f, 409f, 98f, 391f)
                quadTo(116f, 373f, 140f, 373f)
                lineTo(255f, 373f)
                lineTo(255f, 140f)
                quadTo(255f, 116f, 273f, 98f)
                quadTo(291f, 80f, 315f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 527f)
                quadTo(880f, 551f, 862f, 569f)
                quadTo(844f, 587f, 820f, 587f)
                lineTo(706f, 587f)
                lineTo(706f, 820f)
                quadTo(706f, 844f, 688f, 862f)
                quadTo(670f, 880f, 646f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(646f, 820f)
                lineTo(646f, 493f)
                lineTo(140f, 493f)
                lineTo(140f, 820f)
                close()
                moveTo(706f, 527f)
                lineTo(820f, 527f)
                lineTo(820f, 200f)
                lineTo(315f, 200f)
                lineTo(315f, 373f)
                lineTo(632f, 373f)
                quadTo(664f, 373f, 685f, 394f)
                quadTo(706f, 415f, 706f, 447f)
                lineTo(706f, 527f)
                close()
            }
        }.build()
        return _SelectWindow!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindow: ImageVector? = null
