package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Radio: ImageVector
    get() {
        if (_Radio != null) {
            return _Radio!!
        }
        _Radio = ImageVector.Builder(
            name = "Radio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 309f)
                quadTo(80f, 287f, 95f, 270.5f)
                quadTo(110f, 254f, 130f, 246f)
                lineTo(601f, 56f)
                quadTo(611.59f, 51f, 621.79f, 55.5f)
                quadTo(632f, 60f, 636f, 71f)
                quadTo(640f, 82f, 635.82f, 92.12f)
                quadTo(631.64f, 102.25f, 621f, 106f)
                lineTo(286f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 820f)
                close()
                moveTo(388f, 728.82f)
                quadTo(416f, 700.63f, 416f, 659.82f)
                quadTo(416f, 619f, 387.82f, 591f)
                quadTo(359.63f, 563f, 318.82f, 563f)
                quadTo(278f, 563f, 250f, 591.18f)
                quadTo(222f, 619.37f, 222f, 660.18f)
                quadTo(222f, 701f, 250.18f, 729f)
                quadTo(278.37f, 757f, 319.18f, 757f)
                quadTo(360f, 757f, 388f, 728.82f)
                close()
                moveTo(140f, 450f)
                lineTo(660f, 450f)
                lineTo(660f, 419.82f)
                quadTo(660f, 407f, 668.68f, 398.5f)
                quadTo(677.35f, 390f, 690.18f, 390f)
                quadTo(703f, 390f, 711.5f, 398.62f)
                quadTo(720f, 407.25f, 720f, 420f)
                lineTo(720f, 450f)
                lineTo(820f, 450f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 450f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 510f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _Radio!!
    }

@Suppress("ObjectPropertyName")
private var _Radio: ImageVector? = null
