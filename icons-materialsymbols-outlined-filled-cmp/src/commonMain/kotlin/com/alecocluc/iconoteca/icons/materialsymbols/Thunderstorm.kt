package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Thunderstorm: ImageVector
    get() {
        if (_Thunderstorm != null) {
            return _Thunderstorm!!
        }
        _Thunderstorm = ImageVector.Builder(
            name = "Thunderstorm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 920f)
                lineTo(336f, 820f)
                lineTo(260f, 820f)
                lineTo(310f, 680f)
                lineTo(410f, 680f)
                lineTo(367f, 780f)
                lineTo(450f, 780f)
                lineTo(340f, 920f)
                lineTo(300f, 920f)
                close()
                moveTo(570f, 880f)
                lineTo(598f, 800f)
                lineTo(520f, 800f)
                lineTo(563f, 680f)
                lineTo(663f, 680f)
                lineTo(628f, 760f)
                lineTo(710f, 760f)
                lineTo(610f, 880f)
                lineTo(570f, 880f)
                close()
                moveTo(290f, 620f)
                quadTo(203f, 620f, 141.5f, 558.5f)
                quadTo(80f, 497f, 80f, 410f)
                quadTo(80f, 331f, 136.5f, 269f)
                quadTo(193f, 207f, 277f, 201f)
                quadTo(309f, 145f, 361.5f, 112.5f)
                quadTo(414f, 80f, 480f, 80f)
                quadTo(571f, 80f, 632.5f, 137.5f)
                quadTo(694f, 195f, 708f, 280f)
                quadTo(787f, 284f, 833.5f, 333.5f)
                quadTo(880f, 383f, 880f, 450f)
                quadTo(880f, 520f, 830.5f, 570f)
                quadTo(781f, 620f, 710f, 620f)
                lineTo(290f, 620f)
                close()
            }
        }.build()
        return _Thunderstorm!!
    }

@Suppress("ObjectPropertyName")
private var _Thunderstorm: ImageVector? = null
