package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ButtonsAlt: ImageVector
    get() {
        if (_ButtonsAlt != null) {
            return _ButtonsAlt!!
        }
        _ButtonsAlt = ImageVector.Builder(
            name = "ButtonsAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
                moveTo(287f, 505f)
                lineTo(287f, 576f)
                quadTo(287f, 586.4f, 294.12f, 593.2f)
                quadTo(301.23f, 600f, 312.12f, 600f)
                quadTo(323f, 600f, 329.5f, 592.92f)
                quadTo(336f, 585.83f, 336f, 575f)
                lineTo(336f, 505f)
                lineTo(406f, 505f)
                quadTo(416.83f, 505f, 423.92f, 497.88f)
                quadTo(431f, 490.77f, 431f, 479.88f)
                quadTo(431f, 469f, 423.92f, 462f)
                quadTo(416.83f, 455f, 406f, 455f)
                lineTo(336f, 455f)
                lineTo(336f, 384f)
                quadTo(336f, 373.6f, 329.5f, 366.8f)
                quadTo(323f, 360f, 312.12f, 360f)
                quadTo(301.23f, 360f, 294.12f, 366.5f)
                quadTo(287f, 373f, 287f, 384f)
                lineTo(287f, 455f)
                lineTo(217f, 455f)
                quadTo(206.17f, 455f, 199.08f, 462.12f)
                quadTo(192f, 469.23f, 192f, 480.12f)
                quadTo(192f, 491f, 199.08f, 498f)
                quadTo(206.17f, 505f, 217f, 505f)
                lineTo(287f, 505f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ButtonsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ButtonsAlt: ImageVector? = null
