package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignJustifySpaceBetween: ImageVector
    get() {
        if (_AlignJustifySpaceBetween != null) {
            return _AlignJustifySpaceBetween!!
        }
        _AlignJustifySpaceBetween = ImageVector.Builder(
            name = "AlignJustifySpaceBetween",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 880f)
                lineTo(820f, 670f)
                lineTo(720f, 670f)
                lineTo(720f, 290f)
                lineTo(820f, 290f)
                lineTo(820f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(820f, 880f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(140f, 80f)
                lineTo(140f, 290f)
                lineTo(240f, 290f)
                lineTo(240f, 670f)
                lineTo(140f, 670f)
                lineTo(140f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _AlignJustifySpaceBetween!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifySpaceBetween: ImageVector? = null
