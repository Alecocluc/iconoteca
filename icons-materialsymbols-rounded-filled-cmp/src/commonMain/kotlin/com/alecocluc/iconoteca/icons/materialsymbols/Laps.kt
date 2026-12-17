package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Laps: ImageVector
    get() {
        if (_Laps != null) {
            return _Laps!!
        }
        _Laps = ImageVector.Builder(
            name = "Laps",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 440f)
                quadTo(80f, 324f, 160.5f, 242f)
                quadTo(241f, 160f, 357f, 160f)
                lineTo(603f, 160f)
                quadTo(719f, 160f, 799.5f, 242f)
                quadTo(880f, 324f, 880f, 440f)
                quadTo(880f, 546f, 811f, 625f)
                quadTo(742f, 704f, 637f, 718f)
                quadTo(623f, 720f, 611.5f, 712f)
                quadTo(600f, 704f, 600f, 690f)
                quadTo(600f, 676f, 611f, 667.5f)
                quadTo(622f, 659f, 636f, 657f)
                quadTo(716f, 644f, 768f, 582.5f)
                quadTo(820f, 521f, 820f, 440f)
                quadTo(820f, 349f, 757.5f, 284.5f)
                quadTo(695f, 220f, 604f, 220f)
                lineTo(356f, 220f)
                quadTo(265f, 220f, 202.5f, 284.5f)
                quadTo(140f, 349f, 140f, 440f)
                quadTo(140f, 531f, 203.5f, 595.5f)
                quadTo(267f, 660f, 358f, 660f)
                lineTo(391f, 660f)
                lineTo(339f, 607f)
                quadTo(330f, 598f, 330f, 586f)
                quadTo(330f, 574f, 339f, 565f)
                quadTo(348f, 556f, 360f, 556f)
                quadTo(372f, 556f, 381f, 565f)
                lineTo(485f, 669f)
                quadTo(494f, 678f, 494f, 690f)
                quadTo(494f, 702f, 485f, 711f)
                lineTo(381f, 815f)
                quadTo(372f, 824f, 360f, 823.5f)
                quadTo(348f, 823f, 339f, 815f)
                quadTo(330f, 806f, 330f, 793.5f)
                quadTo(330f, 781f, 339f, 772f)
                lineTo(391f, 720f)
                lineTo(358f, 720f)
                quadTo(242f, 720f, 161f, 638f)
                quadTo(80f, 556f, 80f, 440f)
                close()
            }
        }.build()
        return _Laps!!
    }

@Suppress("ObjectPropertyName")
private var _Laps: ImageVector? = null
