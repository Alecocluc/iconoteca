package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Nature: ImageVector
    get() {
        if (_Nature != null) {
            return _Nature!!
        }
        _Nature = ImageVector.Builder(
            name = "Nature",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 820f)
                lineTo(450f, 640f)
                lineTo(360f, 640f)
                quadTo(277f, 640f, 218.5f, 581.5f)
                quadTo(160f, 523f, 160f, 440f)
                quadTo(160f, 380f, 193f, 329.5f)
                quadTo(226f, 279f, 282f, 256f)
                quadTo(291f, 181f, 347.5f, 130.5f)
                quadTo(404f, 80f, 480f, 80f)
                quadTo(556f, 80f, 612.5f, 130.5f)
                quadTo(669f, 181f, 678f, 256f)
                quadTo(734f, 279f, 767f, 329.5f)
                quadTo(800f, 380f, 800f, 440f)
                quadTo(800f, 523f, 741.5f, 581.5f)
                quadTo(683f, 640f, 600f, 640f)
                lineTo(510f, 640f)
                lineTo(510f, 820f)
                lineTo(710f, 820f)
                quadTo(722.75f, 820f, 731.38f, 828.68f)
                quadTo(740f, 837.35f, 740f, 850.18f)
                quadTo(740f, 863f, 731.38f, 871.5f)
                quadTo(722.75f, 880f, 710f, 880f)
                lineTo(260f, 880f)
                quadTo(247.25f, 880f, 238.63f, 871.32f)
                quadTo(230f, 862.65f, 230f, 849.82f)
                quadTo(230f, 837f, 238.63f, 828.5f)
                quadTo(247.25f, 820f, 260f, 820f)
                lineTo(450f, 820f)
                close()
                moveTo(360f, 580f)
                lineTo(600f, 580f)
                quadTo(658.33f, 580f, 699.17f, 539.17f)
                quadTo(740f, 498.33f, 740f, 440f)
                quadTo(740f, 398f, 716f, 363.5f)
                quadTo(692f, 329f, 654f, 312f)
                lineTo(622f, 298f)
                lineTo(618f, 263f)
                quadTo(611f, 210f, 572f, 175f)
                quadTo(533f, 140f, 480f, 140f)
                quadTo(427f, 140f, 388f, 175f)
                quadTo(349f, 210f, 342f, 263f)
                lineTo(338f, 298f)
                lineTo(306f, 312f)
                quadTo(268f, 329f, 244f, 363.73f)
                quadTo(220f, 398.45f, 220f, 440.12f)
                quadTo(220f, 498f, 260.83f, 539f)
                quadTo(301.67f, 580f, 360f, 580f)
                close()
                moveTo(480f, 360f)
                close()
            }
        }.build()
        return _Nature!!
    }

@Suppress("ObjectPropertyName")
private var _Nature: ImageVector? = null
