package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsHockey: ImageVector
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
                moveTo(80f, 800f)
                lineTo(80f, 715f)
                quadTo(80f, 697f, 91f, 686f)
                quadTo(102f, 675f, 120f, 675f)
                lineTo(140f, 675f)
                lineTo(140f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(184f, 800f)
                lineTo(184f, 675f)
                lineTo(359f, 675f)
                lineTo(402f, 581f)
                lineTo(451f, 678f)
                lineTo(405f, 779f)
                quadTo(400f, 790f, 390.5f, 795f)
                quadTo(381f, 800f, 369f, 800f)
                lineTo(184f, 800f)
                close()
                moveTo(820f, 800f)
                lineTo(820f, 675f)
                lineTo(840f, 675f)
                quadTo(858f, 675f, 869f, 686f)
                quadTo(880f, 697f, 880f, 715f)
                lineTo(880f, 800f)
                lineTo(820f, 800f)
                close()
                moveTo(776f, 800f)
                lineTo(591f, 800f)
                quadTo(579f, 800f, 569.5f, 795f)
                quadTo(560f, 790f, 555f, 779f)
                lineTo(273f, 160f)
                lineTo(366f, 160f)
                lineTo(480f, 410f)
                lineTo(594f, 160f)
                lineTo(687f, 160f)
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
