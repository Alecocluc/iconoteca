package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WeatherMix: ImageVector
    get() {
        if (_WeatherMix != null) {
            return _WeatherMix!!
        }
        _WeatherMix = ImageVector.Builder(
            name = "WeatherMix",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(465f, 905.5f)
                quadTo(450f, 891f, 450f, 871f)
                quadTo(450f, 861f, 453.5f, 852.5f)
                quadTo(457f, 844f, 464f, 837f)
                lineTo(500f, 804f)
                lineTo(536f, 837f)
                quadTo(543f, 844f, 546.5f, 852.5f)
                quadTo(550f, 861f, 550f, 871f)
                quadTo(550f, 891f, 535f, 905.5f)
                quadTo(520f, 920f, 500f, 920f)
                quadTo(480f, 920f, 465f, 905.5f)
                close()
                moveTo(359f, 855f)
                lineTo(324f, 820f)
                lineTo(435f, 709f)
                lineTo(470f, 744f)
                lineTo(359f, 855f)
                close()
                moveTo(620f, 798f)
                lineTo(567f, 745f)
                lineTo(620f, 692f)
                lineTo(673f, 745f)
                lineTo(620f, 798f)
                close()
                moveTo(260f, 798f)
                lineTo(207f, 745f)
                lineTo(260f, 692f)
                lineTo(313f, 745f)
                lineTo(260f, 798f)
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
        return _WeatherMix!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherMix: ImageVector? = null
