package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CreditScore: ImageVector
    get() {
        if (_CreditScore != null) {
            return _CreditScore!!
        }
        _CreditScore = ImageVector.Builder(
            name = "CreditScore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 320f)
                lineTo(820f, 320f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 320f)
                close()
                moveTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 429f)
                quadTo(880f, 441.75f, 871.38f, 450.37f)
                quadTo(862.75f, 459f, 850f, 459f)
                lineTo(140f, 459f)
                lineTo(140f, 740f)
                lineTo(343f, 740f)
                quadTo(355.75f, 740f, 364.38f, 748.68f)
                quadTo(373f, 757.35f, 373f, 770.18f)
                quadTo(373f, 783f, 364.38f, 791.5f)
                quadTo(355.75f, 800f, 343f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 620f)
                lineTo(140f, 709f)
                lineTo(140f, 220f)
                close()
                moveTo(598f, 868f)
                quadTo(593f, 868f, 587.5f, 866f)
                quadTo(582f, 864f, 577f, 859f)
                lineTo(449f, 731f)
                quadTo(440f, 722f, 440.5f, 709.5f)
                quadTo(441f, 697f, 450.21f, 687.61f)
                quadTo(458.66f, 679f, 471.33f, 679f)
                quadTo(484f, 679f, 493f, 688f)
                lineTo(598f, 794f)
                lineTo(816f, 576f)
                quadTo(825.07f, 567f, 837.53f, 567.5f)
                quadTo(850f, 568f, 859f, 577f)
                quadTo(867.25f, 586f, 867.63f, 598f)
                quadTo(868f, 610f, 859f, 619f)
                lineTo(619f, 859f)
                quadTo(614f, 864f, 608.91f, 866f)
                quadTo(603.82f, 868f, 598f, 868f)
                close()
            }
        }.build()
        return _CreditScore!!
    }

@Suppress("ObjectPropertyName")
private var _CreditScore: ImageVector? = null
