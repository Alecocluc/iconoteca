package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArrowsUpDownCircle: ImageVector
    get() {
        if (_ArrowsUpDownCircle != null) {
            return _ArrowsUpDownCircle!!
        }
        _ArrowsUpDownCircle = ImageVector.Builder(
            name = "ArrowsUpDownCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 726f)
                lineTo(626f, 580f)
                lineTo(584f, 538f)
                lineTo(510f, 612f)
                lineTo(510f, 348f)
                lineTo(584f, 422f)
                lineTo(626f, 380f)
                lineTo(480f, 234f)
                lineTo(334f, 380f)
                lineTo(376f, 422f)
                lineTo(450f, 348f)
                lineTo(450f, 612f)
                lineTo(376f, 538f)
                lineTo(334f, 580f)
                lineTo(480f, 726f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(479.51f, 820f)
                quadTo(621.03f, 820f, 720.51f, 721f)
                quadTo(820f, 622f, 820f, 480.49f)
                quadTo(820f, 338.97f, 720.51f, 239.49f)
                quadTo(621.03f, 140f, 479.51f, 140f)
                quadTo(338f, 140f, 239f, 239.49f)
                quadTo(140f, 338.97f, 140f, 480.49f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 479.51f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ArrowsUpDownCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsUpDownCircle: ImageVector? = null
