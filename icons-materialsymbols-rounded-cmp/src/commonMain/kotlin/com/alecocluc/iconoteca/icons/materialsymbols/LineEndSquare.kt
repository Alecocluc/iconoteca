package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineEndSquare: ImageVector
    get() {
        if (_LineEndSquare != null) {
            return _LineEndSquare!!
        }
        _LineEndSquare = ImageVector.Builder(
            name = "LineEndSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 640f)
                lineTo(820f, 640f)
                lineTo(820f, 320f)
                lineTo(500f, 320f)
                lineTo(500f, 640f)
                close()
                moveTo(470f, 700f)
                quadTo(457.25f, 700f, 448.63f, 691.37f)
                quadTo(440f, 682.75f, 440f, 670f)
                lineTo(440f, 510f)
                lineTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 290f)
                quadTo(440f, 277.25f, 448.63f, 268.62f)
                quadTo(457.25f, 260f, 470f, 260f)
                lineTo(850f, 260f)
                quadTo(862.75f, 260f, 871.38f, 268.62f)
                quadTo(880f, 277.25f, 880f, 290f)
                lineTo(880f, 670f)
                quadTo(880f, 682.75f, 871.38f, 691.37f)
                quadTo(862.75f, 700f, 850f, 700f)
                lineTo(470f, 700f)
                close()
                moveTo(660f, 480f)
                close()
            }
        }.build()
        return _LineEndSquare!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndSquare: ImageVector? = null
