package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WeatherHail: ImageVector
    get() {
        if (_WeatherHail != null) {
            return _WeatherHail!!
        }
        _WeatherHail = ImageVector.Builder(
            name = "WeatherHail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 918f)
                lineTo(447f, 865f)
                lineTo(500f, 812f)
                lineTo(553f, 865f)
                lineTo(500f, 918f)
                close()
                moveTo(362f, 858f)
                lineTo(327f, 823f)
                lineTo(438f, 712f)
                lineTo(473f, 747f)
                lineTo(362f, 858f)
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
        return _WeatherHail!!
    }

@Suppress("ObjectPropertyName")
private var _WeatherHail: ImageVector? = null
