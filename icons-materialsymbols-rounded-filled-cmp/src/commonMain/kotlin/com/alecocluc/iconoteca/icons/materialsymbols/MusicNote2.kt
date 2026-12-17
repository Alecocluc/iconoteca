package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MusicNote2: ImageVector
    get() {
        if (_MusicNote2 != null) {
            return _MusicNote2!!
        }
        _MusicNote2 = ImageVector.Builder(
            name = "MusicNote2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(124.5f, 796.5f)
                quadTo(81f, 753f, 81f, 690f)
                quadTo(81f, 627f, 124.5f, 583.5f)
                quadTo(168f, 540f, 231f, 540f)
                quadTo(259f, 540f, 281.5f, 548f)
                quadTo(304f, 556f, 321f, 570f)
                lineTo(321f, 225f)
                quadTo(321f, 214f, 328f, 206f)
                quadTo(335f, 198f, 346f, 196f)
                lineTo(765f, 126f)
                quadTo(779f, 124f, 789.5f, 132.5f)
                quadTo(800f, 141f, 800f, 155f)
                lineTo(800f, 610f)
                quadTo(800f, 673f, 756.5f, 716.5f)
                quadTo(713f, 760f, 650f, 760f)
                quadTo(587f, 760f, 543.5f, 716.5f)
                quadTo(500f, 673f, 500f, 610f)
                quadTo(500f, 547f, 543.5f, 503.5f)
                quadTo(587f, 460f, 650f, 460f)
                quadTo(678f, 460f, 700.5f, 468f)
                quadTo(723f, 476f, 740f, 490f)
                lineTo(740f, 306f)
                lineTo(381f, 366f)
                lineTo(381f, 690f)
                quadTo(381f, 753f, 337.5f, 796.5f)
                quadTo(294f, 840f, 231f, 840f)
                quadTo(168f, 840f, 124.5f, 796.5f)
                close()
            }
        }.build()
        return _MusicNote2!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNote2: ImageVector? = null
