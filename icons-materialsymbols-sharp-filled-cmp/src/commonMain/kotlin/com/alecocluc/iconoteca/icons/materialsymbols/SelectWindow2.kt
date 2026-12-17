package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SelectWindow2: ImageVector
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
                moveTo(820f, 592f)
                lineTo(820f, 268f)
                lineTo(244f, 268f)
                lineTo(244f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 592f)
                lineTo(820f, 592f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 328f)
                lineTo(760f, 328f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _SelectWindow2!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindow2: ImageVector? = null
