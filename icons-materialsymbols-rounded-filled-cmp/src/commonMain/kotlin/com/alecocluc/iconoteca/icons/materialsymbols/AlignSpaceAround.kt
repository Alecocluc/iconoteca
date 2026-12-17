package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlignSpaceAround: ImageVector
    get() {
        if (_AlignSpaceAround != null) {
            return _AlignSpaceAround!!
        }
        _AlignSpaceAround = ImageVector.Builder(
            name = "AlignSpaceAround",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 710f)
                quadTo(307.25f, 710f, 298.63f, 701.37f)
                quadTo(290f, 692.75f, 290f, 680f)
                lineTo(290f, 640f)
                quadTo(290f, 627.25f, 298.63f, 618.62f)
                quadTo(307.25f, 610f, 320f, 610f)
                lineTo(640f, 610f)
                quadTo(652.75f, 610f, 661.38f, 618.62f)
                quadTo(670f, 627.25f, 670f, 640f)
                lineTo(670f, 680f)
                quadTo(670f, 692.75f, 661.38f, 701.37f)
                quadTo(652.75f, 710f, 640f, 710f)
                lineTo(320f, 710f)
                close()
                moveTo(320f, 350f)
                quadTo(307.25f, 350f, 298.63f, 341.37f)
                quadTo(290f, 332.75f, 290f, 320f)
                lineTo(290f, 280f)
                quadTo(290f, 267.25f, 298.63f, 258.62f)
                quadTo(307.25f, 250f, 320f, 250f)
                lineTo(640f, 250f)
                quadTo(652.75f, 250f, 661.38f, 258.62f)
                quadTo(670f, 267.25f, 670f, 280f)
                lineTo(670f, 320f)
                quadTo(670f, 332.75f, 661.38f, 341.37f)
                quadTo(652.75f, 350f, 640f, 350f)
                lineTo(320f, 350f)
                close()
                moveTo(110f, 880f)
                quadTo(97.25f, 880f, 88.63f, 871.32f)
                quadTo(80f, 862.65f, 80f, 849.82f)
                quadTo(80f, 837f, 88.63f, 828.5f)
                quadTo(97.25f, 820f, 110f, 820f)
                lineTo(850f, 820f)
                quadTo(862.75f, 820f, 871.38f, 828.68f)
                quadTo(880f, 837.35f, 880f, 850.18f)
                quadTo(880f, 863f, 871.38f, 871.5f)
                quadTo(862.75f, 880f, 850f, 880f)
                lineTo(110f, 880f)
                close()
                moveTo(110f, 140f)
                quadTo(97.25f, 140f, 88.63f, 131.32f)
                quadTo(80f, 122.65f, 80f, 109.82f)
                quadTo(80f, 97f, 88.63f, 88.5f)
                quadTo(97.25f, 80f, 110f, 80f)
                lineTo(850f, 80f)
                quadTo(862.75f, 80f, 871.38f, 88.68f)
                quadTo(880f, 97.35f, 880f, 110.18f)
                quadTo(880f, 123f, 871.38f, 131.5f)
                quadTo(862.75f, 140f, 850f, 140f)
                lineTo(110f, 140f)
                close()
            }
        }.build()
        return _AlignSpaceAround!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSpaceAround: ImageVector? = null
