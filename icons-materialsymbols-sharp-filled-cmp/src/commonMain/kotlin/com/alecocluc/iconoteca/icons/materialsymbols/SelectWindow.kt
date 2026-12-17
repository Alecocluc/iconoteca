package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SelectWindow: ImageVector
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
                moveTo(80f, 880f)
                lineTo(80f, 373f)
                lineTo(255f, 373f)
                lineTo(255f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 587f)
                lineTo(706f, 587f)
                lineTo(706f, 880f)
                lineTo(80f, 880f)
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
                lineTo(706f, 373f)
                lineTo(706f, 527f)
                close()
            }
        }.build()
        return _SelectWindow!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindow: ImageVector? = null
