package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SportsHockey: ImageVector
    get() {
        if (_SportsHockey != null) {
            return _SportsHockey!!
        }
        _SportsHockey = ImageVector.Builder(
            name = "SportsHockey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 715f)
                quadTo(80f, 698f, 91.5f, 686.5f)
                quadTo(103f, 675f, 120f, 675f)
                lineTo(140f, 675f)
                lineTo(140f, 800f)
                lineTo(120f, 800f)
                quadTo(103f, 800f, 91.5f, 788.5f)
                quadTo(80f, 777f, 80f, 760f)
                close()
                moveTo(184f, 800f)
                lineTo(184f, 675f)
                lineTo(359f, 675f)
                lineTo(402f, 581f)
                lineTo(451f, 678f)
                lineTo(405f, 779f)
                quadTo(400f, 790f, 390f, 795f)
                quadTo(380f, 800f, 369f, 800f)
                lineTo(184f, 800f)
                close()
                moveTo(880f, 760f)
                quadTo(880f, 777f, 868.5f, 788.5f)
                quadTo(857f, 800f, 840f, 800f)
                lineTo(820f, 800f)
                lineTo(820f, 675f)
                lineTo(840f, 675f)
                quadTo(857f, 675f, 868.5f, 686.5f)
                quadTo(880f, 698f, 880f, 715f)
                lineTo(880f, 760f)
                close()
                moveTo(776f, 800f)
                lineTo(591f, 800f)
                quadTo(580f, 800f, 570f, 795f)
                quadTo(560f, 790f, 555f, 779f)
                lineTo(300f, 220f)
                quadTo(290f, 199f, 303f, 179.5f)
                quadTo(316f, 160f, 339f, 160f)
                quadTo(352f, 160f, 362f, 167f)
                quadTo(372f, 174f, 377f, 185f)
                lineTo(480f, 410f)
                lineTo(583f, 185f)
                quadTo(588f, 174f, 598f, 167f)
                quadTo(608f, 160f, 621f, 160f)
                quadTo(644f, 160f, 657f, 179.5f)
                quadTo(670f, 199f, 660f, 220f)
                lineTo(527f, 513f)
                lineTo(601f, 675f)
                lineTo(776f, 675f)
                lineTo(776f, 800f)
                close()
            }
        }.build()
        return _SportsHockey!!
    }

@Suppress("ObjectPropertyName")
private var _SportsHockey: ImageVector? = null
