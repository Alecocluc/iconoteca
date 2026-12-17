package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Transform: ImageVector
    get() {
        if (_Transform != null) {
            return _Transform!!
        }
        _Transform = ImageVector.Builder(
            name = "Transform",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 920f)
                lineTo(488f, 768f)
                lineTo(530f, 726f)
                lineTo(610f, 806f)
                lineTo(610f, 667f)
                lineTo(350f, 667f)
                quadTo(324f, 667f, 307f, 650f)
                quadTo(290f, 633f, 290f, 607f)
                lineTo(290f, 353f)
                lineTo(80f, 353f)
                lineTo(80f, 293f)
                lineTo(290f, 293f)
                lineTo(290f, 154f)
                lineTo(210f, 234f)
                lineTo(168f, 192f)
                lineTo(320f, 40f)
                lineTo(472f, 192f)
                lineTo(430f, 234f)
                lineTo(350f, 154f)
                lineTo(350f, 607f)
                lineTo(880f, 607f)
                lineTo(880f, 667f)
                lineTo(670f, 667f)
                lineTo(670f, 806f)
                lineTo(750f, 726f)
                lineTo(792f, 768f)
                lineTo(640f, 920f)
                close()
                moveTo(610f, 547f)
                lineTo(610f, 353f)
                lineTo(410f, 353f)
                lineTo(410f, 293f)
                lineTo(610f, 293f)
                quadTo(636f, 293f, 653f, 310f)
                quadTo(670f, 327f, 670f, 353f)
                lineTo(670f, 547f)
                lineTo(610f, 547f)
                close()
            }
        }.build()
        return _Transform!!
    }

@Suppress("ObjectPropertyName")
private var _Transform: ImageVector? = null
