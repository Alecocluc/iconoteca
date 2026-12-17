package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignJustifySpaceBetween: ImageVector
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
                moveTo(828.5f, 871.37f)
                quadTo(820f, 862.75f, 820f, 850f)
                lineTo(820f, 670f)
                lineTo(750f, 670f)
                quadTo(737.25f, 670f, 728.63f, 661.37f)
                quadTo(720f, 652.75f, 720f, 640f)
                lineTo(720f, 320f)
                quadTo(720f, 307.25f, 728.63f, 298.62f)
                quadTo(737.25f, 290f, 750f, 290f)
                lineTo(820f, 290f)
                lineTo(820f, 110f)
                quadTo(820f, 97.25f, 828.68f, 88.62f)
                quadTo(837.35f, 80f, 850.18f, 80f)
                quadTo(863f, 80f, 871.5f, 88.62f)
                quadTo(880f, 97.25f, 880f, 110f)
                lineTo(880f, 850f)
                quadTo(880f, 862.75f, 871.32f, 871.37f)
                quadTo(862.65f, 880f, 849.82f, 880f)
                quadTo(837f, 880f, 828.5f, 871.37f)
                close()
                moveTo(109.82f, 880f)
                quadTo(97f, 880f, 88.5f, 871.37f)
                quadTo(80f, 862.75f, 80f, 850f)
                lineTo(80f, 110f)
                quadTo(80f, 97.25f, 88.68f, 88.62f)
                quadTo(97.35f, 80f, 110.18f, 80f)
                quadTo(123f, 80f, 131.5f, 88.62f)
                quadTo(140f, 97.25f, 140f, 110f)
                lineTo(140f, 290f)
                lineTo(210f, 290f)
                quadTo(222.75f, 290f, 231.38f, 298.62f)
                quadTo(240f, 307.25f, 240f, 320f)
                lineTo(240f, 640f)
                quadTo(240f, 652.75f, 231.38f, 661.37f)
                quadTo(222.75f, 670f, 210f, 670f)
                lineTo(140f, 670f)
                lineTo(140f, 850f)
                quadTo(140f, 862.75f, 131.32f, 871.37f)
                quadTo(122.65f, 880f, 109.82f, 880f)
                close()
            }
        }.build()
        return _AlignJustifySpaceBetween!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifySpaceBetween: ImageVector? = null
