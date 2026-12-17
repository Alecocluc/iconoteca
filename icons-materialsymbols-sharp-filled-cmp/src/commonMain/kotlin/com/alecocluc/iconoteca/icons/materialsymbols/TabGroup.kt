package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TabGroup: ImageVector
    get() {
        if (_TabGroup != null) {
            return _TabGroup!!
        }
        _TabGroup = ImageVector.Builder(
            name = "TabGroup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(520f, 320f)
                lineTo(820f, 320f)
                lineTo(820f, 140f)
                lineTo(520f, 140f)
                lineTo(520f, 320f)
                close()
            }
        }.build()
        return _TabGroup!!
    }

@Suppress("ObjectPropertyName")
private var _TabGroup: ImageVector? = null
