package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LineStartSquare: ImageVector
    get() {
        if (_LineStartSquare != null) {
            return _LineStartSquare!!
        }
        _LineStartSquare = ImageVector.Builder(
            name = "LineStartSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 640f)
                lineTo(460f, 640f)
                lineTo(460f, 320f)
                lineTo(140f, 320f)
                lineTo(140f, 640f)
                close()
                moveTo(110f, 700f)
                quadTo(97.25f, 700f, 88.63f, 691.37f)
                quadTo(80f, 682.75f, 80f, 670f)
                lineTo(80f, 290f)
                quadTo(80f, 277.25f, 88.63f, 268.62f)
                quadTo(97.25f, 260f, 110f, 260f)
                lineTo(490f, 260f)
                quadTo(502.75f, 260f, 511.38f, 268.62f)
                quadTo(520f, 277.25f, 520f, 290f)
                lineTo(520f, 450f)
                lineTo(850f, 450f)
                quadTo(862.75f, 450f, 871.38f, 458.68f)
                quadTo(880f, 467.35f, 880f, 480.18f)
                quadTo(880f, 493f, 871.38f, 501.5f)
                quadTo(862.75f, 510f, 850f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 670f)
                quadTo(520f, 682.75f, 511.38f, 691.37f)
                quadTo(502.75f, 700f, 490f, 700f)
                lineTo(110f, 700f)
                close()
                moveTo(300f, 480f)
                close()
            }
        }.build()
        return _LineStartSquare!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartSquare: ImageVector? = null
