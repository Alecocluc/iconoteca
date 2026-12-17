package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SoloDining: ImageVector
    get() {
        if (_SoloDining != null) {
            return _SoloDining!!
        }
        _SoloDining = ImageVector.Builder(
            name = "SoloDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(377f, 304f)
                quadTo(330f, 304f, 297.5f, 271.5f)
                quadTo(265f, 239f, 265f, 192f)
                quadTo(265f, 146f, 297.5f, 113f)
                quadTo(330f, 80f, 377f, 80f)
                quadTo(423f, 80f, 456f, 113f)
                quadTo(489f, 146f, 489f, 192f)
                quadTo(489f, 239f, 456f, 271.5f)
                quadTo(423f, 304f, 377f, 304f)
                close()
                moveTo(70f, 880f)
                quadTo(57f, 880f, 48.5f, 871.5f)
                quadTo(40f, 863f, 40f, 850f)
                quadTo(40f, 837f, 48.5f, 828.5f)
                quadTo(57f, 820f, 70f, 820f)
                lineTo(121f, 820f)
                lineTo(121f, 483f)
                quadTo(121f, 457f, 144f, 430f)
                quadTo(167f, 403f, 208f, 383f)
                quadTo(245f, 365f, 288.5f, 355f)
                quadTo(332f, 345f, 377f, 345f)
                quadTo(422f, 345f, 466.5f, 355.5f)
                quadTo(511f, 366f, 548f, 385f)
                quadTo(587f, 405f, 609.5f, 431f)
                quadTo(632f, 457f, 632f, 483f)
                lineTo(632f, 566f)
                quadTo(632f, 579f, 623.5f, 587.5f)
                quadTo(615f, 596f, 602f, 596f)
                lineTo(535f, 596f)
                quadTo(506f, 596f, 487.5f, 619f)
                quadTo(469f, 642f, 477f, 671f)
                lineTo(514f, 820f)
                lineTo(579f, 820f)
                quadTo(576f, 814f, 574f, 808f)
                quadTo(572f, 802f, 570f, 795f)
                lineTo(544f, 693f)
                quadTo(540f, 679f, 549f, 667.5f)
                quadTo(558f, 656f, 573f, 656f)
                lineTo(879f, 656f)
                quadTo(894f, 656f, 903f, 667.5f)
                quadTo(912f, 679f, 908f, 693f)
                lineTo(882f, 795f)
                quadTo(880f, 802f, 878f, 808f)
                quadTo(876f, 814f, 873f, 820f)
                lineTo(890f, 820f)
                quadTo(903f, 820f, 911.5f, 828.5f)
                quadTo(920f, 837f, 920f, 850f)
                quadTo(920f, 863f, 911.5f, 871.5f)
                quadTo(903f, 880f, 890f, 880f)
                lineTo(70f, 880f)
                close()
            }
        }.build()
        return _SoloDining!!
    }

@Suppress("ObjectPropertyName")
private var _SoloDining: ImageVector? = null
