package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HowToVote: ImageVector
    get() {
        if (_HowToVote != null) {
            return _HowToVote!!
        }
        _HowToVote = ImageVector.Builder(
            name = "HowToVote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 622f)
                lineTo(255f, 473f)
                lineTo(298f, 516f)
                lineTo(180f, 645f)
                lineTo(780f, 645f)
                lineTo(669f, 519f)
                lineTo(712f, 476f)
                lineTo(840f, 622f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 705f)
                lineTo(180f, 705f)
                lineTo(180f, 820f)
                close()
                moveTo(485f, 618f)
                lineTo(243f, 375f)
                lineTo(541f, 77f)
                lineTo(783f, 320f)
                lineTo(485f, 618f)
                close()
                moveTo(483f, 526f)
                lineTo(691f, 318f)
                lineTo(541f, 168f)
                lineTo(333f, 376f)
                lineTo(483f, 526f)
                close()
                moveTo(180f, 820f)
                lineTo(180f, 705f)
                lineTo(180f, 820f)
                close()
            }
        }.build()
        return _HowToVote!!
    }

@Suppress("ObjectPropertyName")
private var _HowToVote: ImageVector? = null
