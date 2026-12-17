package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignSpaceBetween: ImageVector
    get() {
        if (_AlignSpaceBetween != null) {
            return _AlignSpaceBetween!!
        }
        _AlignSpaceBetween = ImageVector.Builder(
            name = "AlignSpaceBetween",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 880f)
                quadTo(97.25f, 880f, 88.63f, 871.32f)
                quadTo(80f, 862.65f, 80f, 849.82f)
                quadTo(80f, 837f, 88.63f, 828.5f)
                quadTo(97.25f, 820f, 110f, 820f)
                lineTo(290f, 820f)
                lineTo(290f, 750f)
                quadTo(290f, 737.25f, 298.63f, 728.62f)
                quadTo(307.25f, 720f, 320f, 720f)
                lineTo(640f, 720f)
                quadTo(652.75f, 720f, 661.38f, 728.62f)
                quadTo(670f, 737.25f, 670f, 750f)
                lineTo(670f, 820f)
                lineTo(850f, 820f)
                quadTo(862.75f, 820f, 871.38f, 828.68f)
                quadTo(880f, 837.35f, 880f, 850.18f)
                quadTo(880f, 863f, 871.38f, 871.5f)
                quadTo(862.75f, 880f, 850f, 880f)
                lineTo(110f, 880f)
                close()
                moveTo(320f, 240f)
                quadTo(307.25f, 240f, 298.63f, 231.37f)
                quadTo(290f, 222.75f, 290f, 210f)
                lineTo(290f, 140f)
                lineTo(110f, 140f)
                quadTo(97.25f, 140f, 88.63f, 131.32f)
                quadTo(80f, 122.65f, 80f, 109.82f)
                quadTo(80f, 97f, 88.63f, 88.5f)
                quadTo(97.25f, 80f, 110f, 80f)
                lineTo(850f, 80f)
                quadTo(862.75f, 80f, 871.38f, 88.68f)
                quadTo(880f, 97.35f, 880f, 110.18f)
                quadTo(880f, 123f, 871.38f, 131.5f)
                quadTo(862.75f, 140f, 850f, 140f)
                lineTo(670f, 140f)
                lineTo(670f, 210f)
                quadTo(670f, 222.75f, 661.38f, 231.37f)
                quadTo(652.75f, 240f, 640f, 240f)
                lineTo(320f, 240f)
                close()
            }
        }.build()
        return _AlignSpaceBetween!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSpaceBetween: ImageVector? = null
