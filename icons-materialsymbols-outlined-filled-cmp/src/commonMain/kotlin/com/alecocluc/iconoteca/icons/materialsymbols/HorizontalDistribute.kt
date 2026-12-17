package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HorizontalDistribute: ImageVector
    get() {
        if (_HorizontalDistribute != null) {
            return _HorizontalDistribute!!
        }
        _HorizontalDistribute = ImageVector.Builder(
            name = "HorizontalDistribute",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(140f, 80f)
                lineTo(140f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(430f, 680f)
                lineTo(430f, 280f)
                lineTo(530f, 280f)
                lineTo(530f, 680f)
                lineTo(430f, 680f)
                close()
                moveTo(820f, 880f)
                lineTo(820f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(820f, 880f)
                close()
            }
        }.build()
        return _HorizontalDistribute!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalDistribute: ImageVector? = null
