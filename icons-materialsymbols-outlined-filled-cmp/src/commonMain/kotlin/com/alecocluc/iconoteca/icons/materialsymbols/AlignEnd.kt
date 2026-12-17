package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignEnd: ImageVector
    get() {
        if (_AlignEnd != null) {
            return _AlignEnd!!
        }
        _AlignEnd = ImageVector.Builder(
            name = "AlignEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(290f, 430f)
                lineTo(290f, 330f)
                lineTo(670f, 330f)
                lineTo(670f, 430f)
                lineTo(290f, 430f)
                close()
                moveTo(290f, 670f)
                lineTo(290f, 570f)
                lineTo(670f, 570f)
                lineTo(670f, 670f)
                lineTo(290f, 670f)
                close()
            }
        }.build()
        return _AlignEnd!!
    }

@Suppress("ObjectPropertyName")
private var _AlignEnd: ImageVector? = null
