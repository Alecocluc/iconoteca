package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignJustifySpaceAround: ImageVector
    get() {
        if (_AlignJustifySpaceAround != null) {
            return _AlignJustifySpaceAround!!
        }
        _AlignJustifySpaceAround = ImageVector.Builder(
            name = "AlignJustifySpaceAround",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 670f)
                quadTo(627.25f, 670f, 618.63f, 661.37f)
                quadTo(610f, 652.75f, 610f, 640f)
                lineTo(610f, 320f)
                quadTo(610f, 307.25f, 618.63f, 298.62f)
                quadTo(627.25f, 290f, 640f, 290f)
                lineTo(680f, 290f)
                quadTo(692.75f, 290f, 701.38f, 298.62f)
                quadTo(710f, 307.25f, 710f, 320f)
                lineTo(710f, 640f)
                quadTo(710f, 652.75f, 701.38f, 661.37f)
                quadTo(692.75f, 670f, 680f, 670f)
                lineTo(640f, 670f)
                close()
                moveTo(280f, 670f)
                quadTo(267.25f, 670f, 258.63f, 661.37f)
                quadTo(250f, 652.75f, 250f, 640f)
                lineTo(250f, 320f)
                quadTo(250f, 307.25f, 258.63f, 298.62f)
                quadTo(267.25f, 290f, 280f, 290f)
                lineTo(320f, 290f)
                quadTo(332.75f, 290f, 341.38f, 298.62f)
                quadTo(350f, 307.25f, 350f, 320f)
                lineTo(350f, 640f)
                quadTo(350f, 652.75f, 341.38f, 661.37f)
                quadTo(332.75f, 670f, 320f, 670f)
                lineTo(280f, 670f)
                close()
                moveTo(828.5f, 871.37f)
                quadTo(820f, 862.75f, 820f, 850f)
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
                lineTo(140f, 850f)
                quadTo(140f, 862.75f, 131.32f, 871.37f)
                quadTo(122.65f, 880f, 109.82f, 880f)
                close()
            }
        }.build()
        return _AlignJustifySpaceAround!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifySpaceAround: ImageVector? = null
