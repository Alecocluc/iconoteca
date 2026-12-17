package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SentimentStressed: ImageVector
    get() {
        if (_SentimentStressed != null) {
            return _SentimentStressed!!
        }
        _SentimentStressed = ImageVector.Builder(
            name = "SentimentStressed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(298f, 504f)
                lineTo(441f, 400f)
                lineTo(298f, 296f)
                lineTo(262f, 344f)
                lineTo(339f, 400f)
                lineTo(262f, 456f)
                lineTo(298f, 504f)
                close()
                moveTo(662f, 504f)
                lineTo(698f, 456f)
                lineTo(621f, 400f)
                lineTo(698f, 344f)
                lineTo(662f, 296f)
                lineTo(519f, 400f)
                lineTo(662f, 504f)
                close()
                moveTo(420f, 682f)
                lineTo(480f, 622f)
                lineTo(540f, 682f)
                lineTo(600f, 622f)
                lineTo(639f, 661f)
                lineTo(681f, 619f)
                lineTo(600f, 538f)
                lineTo(540f, 598f)
                lineTo(480f, 538f)
                lineTo(420f, 598f)
                lineTo(360f, 538f)
                lineTo(279f, 619f)
                lineTo(321f, 661f)
                lineTo(360f, 622f)
                lineTo(420f, 682f)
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
                moveTo(480f, 480f)
                close()
                moveTo(721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                close()
            }
        }.build()
        return _SentimentStressed!!
    }

@Suppress("ObjectPropertyName")
private var _SentimentStressed: ImageVector? = null
