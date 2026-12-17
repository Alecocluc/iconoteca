package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ViewComfy: ImageVector
    get() {
        if (_ViewComfy != null) {
            return _ViewComfy!!
        }
        _ViewComfy = ImageVector.Builder(
            name = "ViewComfy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 450f)
                quadTo(97.25f, 450f, 88.63f, 441.37f)
                quadTo(80f, 432.75f, 80f, 420f)
                lineTo(80f, 190f)
                quadTo(80f, 177.25f, 88.63f, 168.62f)
                quadTo(97.25f, 160f, 110f, 160f)
                lineTo(850f, 160f)
                quadTo(862.75f, 160f, 871.38f, 168.62f)
                quadTo(880f, 177.25f, 880f, 190f)
                lineTo(880f, 420f)
                quadTo(880f, 432.75f, 871.38f, 441.37f)
                quadTo(862.75f, 450f, 850f, 450f)
                lineTo(110f, 450f)
                close()
                moveTo(413f, 800f)
                quadTo(400.25f, 800f, 391.63f, 791.37f)
                quadTo(383f, 782.75f, 383f, 770f)
                lineTo(383f, 540f)
                quadTo(383f, 527.25f, 391.63f, 518.62f)
                quadTo(400.25f, 510f, 413f, 510f)
                lineTo(850f, 510f)
                quadTo(862.75f, 510f, 871.38f, 518.62f)
                quadTo(880f, 527.25f, 880f, 540f)
                lineTo(880f, 770f)
                quadTo(880f, 782.75f, 871.38f, 791.37f)
                quadTo(862.75f, 800f, 850f, 800f)
                lineTo(413f, 800f)
                close()
                moveTo(110f, 800f)
                quadTo(97.25f, 800f, 88.63f, 791.37f)
                quadTo(80f, 782.75f, 80f, 770f)
                lineTo(80f, 540f)
                quadTo(80f, 527.25f, 88.63f, 518.62f)
                quadTo(97.25f, 510f, 110f, 510f)
                lineTo(293f, 510f)
                quadTo(305.75f, 510f, 314.38f, 518.62f)
                quadTo(323f, 527.25f, 323f, 540f)
                lineTo(323f, 770f)
                quadTo(323f, 782.75f, 314.38f, 791.37f)
                quadTo(305.75f, 800f, 293f, 800f)
                lineTo(110f, 800f)
                close()
            }
        }.build()
        return _ViewComfy!!
    }

@Suppress("ObjectPropertyName")
private var _ViewComfy: ImageVector? = null
