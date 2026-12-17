package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InputCircle: ImageVector
    get() {
        if (_InputCircle != null) {
            return _InputCircle!!
        }
        _InputCircle = ImageVector.Builder(
            name = "InputCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 330f)
                lineTo(294f, 516f)
                lineTo(336f, 558f)
                lineTo(450f, 445f)
                lineTo(450f, 881f)
                lineTo(510f, 881f)
                lineTo(510f, 445f)
                lineTo(624f, 558f)
                lineTo(666f, 516f)
                lineTo(480f, 330f)
                close()
                moveTo(146f, 700f)
                quadTo(114f, 651f, 97f, 595f)
                quadTo(80f, 539f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 539f, 863f, 595f)
                quadTo(846f, 651f, 814f, 700f)
                lineTo(770f, 658f)
                quadTo(795f, 617f, 807.5f, 572.5f)
                quadTo(820f, 528f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 528f, 152.5f, 573f)
                quadTo(165f, 618f, 190f, 658f)
                lineTo(146f, 700f)
                close()
            }
        }.build()
        return _InputCircle!!
    }

@Suppress("ObjectPropertyName")
private var _InputCircle: ImageVector? = null
