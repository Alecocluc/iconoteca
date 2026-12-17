package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Laps: ImageVector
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
                moveTo(360f, 836f)
                lineTo(317f, 794f)
                lineTo(391f, 720f)
                lineTo(358f, 720f)
                quadTo(242f, 720f, 161f, 638f)
                quadTo(80f, 556f, 80f, 440f)
                quadTo(80f, 324f, 160.5f, 242f)
                quadTo(241f, 160f, 357f, 160f)
                lineTo(603f, 160f)
                quadTo(719f, 160f, 799.5f, 242f)
                quadTo(880f, 324f, 880f, 440f)
                quadTo(880f, 557f, 798.5f, 638.5f)
                quadTo(717f, 720f, 600f, 720f)
                lineTo(600f, 660f)
                quadTo(692f, 660f, 756f, 596f)
                quadTo(820f, 532f, 820f, 440f)
                quadTo(820f, 349f, 757.5f, 284.5f)
                quadTo(695f, 220f, 604f, 220f)
                lineTo(356f, 220f)
                quadTo(265f, 220f, 202.5f, 284.5f)
                quadTo(140f, 349f, 140f, 440f)
                quadTo(140f, 531f, 203.5f, 595.5f)
                quadTo(267f, 660f, 358f, 660f)
                lineTo(392f, 660f)
                lineTo(318f, 586f)
                lineTo(360f, 544f)
                lineTo(506f, 690f)
                lineTo(360f, 836f)
                close()
            }
        }.build()
        return _Laps!!
    }

@Suppress("ObjectPropertyName")
private var _Laps: ImageVector? = null
