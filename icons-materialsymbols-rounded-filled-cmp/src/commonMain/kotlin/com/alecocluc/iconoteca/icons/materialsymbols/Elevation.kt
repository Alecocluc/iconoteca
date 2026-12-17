package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Elevation: ImageVector
    get() {
        if (_Elevation != null) {
            return _Elevation!!
        }
        _Elevation = ImageVector.Builder(
            name = "Elevation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 840f)
                lineTo(141f, 840f)
                quadTo(123f, 840f, 114f, 824f)
                quadTo(105f, 808f, 116f, 793f)
                lineTo(322f, 505f)
                quadTo(330f, 493f, 343f, 486.5f)
                quadTo(356f, 480f, 370f, 480f)
                lineTo(542f, 480f)
                lineTo(787f, 194f)
                quadTo(801f, 178f, 820.5f, 185f)
                quadTo(840f, 192f, 840f, 213f)
                lineTo(840f, 780f)
                quadTo(840f, 805f, 822.5f, 822.5f)
                quadTo(805f, 840f, 780f, 840f)
                close()
                moveTo(289f, 380f)
                lineTo(161f, 559f)
                quadTo(153f, 569f, 141.5f, 571.5f)
                quadTo(130f, 574f, 120f, 566f)
                quadTo(110f, 558f, 107.5f, 546f)
                quadTo(105f, 534f, 113f, 524f)
                lineTo(241f, 345f)
                quadTo(249f, 333f, 262.5f, 326.5f)
                quadTo(276f, 320f, 290f, 320f)
                lineTo(460f, 320f)
                lineTo(625f, 128f)
                quadTo(633f, 118f, 645f, 117f)
                quadTo(657f, 116f, 667f, 124f)
                quadTo(677f, 132f, 678f, 144.5f)
                quadTo(679f, 157f, 671f, 167f)
                lineTo(506f, 359f)
                quadTo(498f, 369f, 486f, 374.5f)
                quadTo(474f, 380f, 460f, 380f)
                lineTo(289f, 380f)
                close()
            }
        }.build()
        return _Elevation!!
    }

@Suppress("ObjectPropertyName")
private var _Elevation: ImageVector? = null
