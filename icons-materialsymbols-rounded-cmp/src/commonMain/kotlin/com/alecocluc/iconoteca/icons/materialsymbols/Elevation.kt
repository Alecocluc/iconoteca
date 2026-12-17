package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Elevation: ImageVector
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
                quadTo(330.31f, 492.88f, 343.16f, 486.44f)
                quadTo(356f, 480f, 370f, 480f)
                lineTo(542f, 480f)
                lineTo(787f, 194f)
                quadTo(801f, 178f, 820.5f, 185.07f)
                quadTo(840f, 192.15f, 840f, 213f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                close()
                moveTo(289f, 380f)
                lineTo(161f, 559f)
                quadTo(153f, 569f, 141.52f, 571.5f)
                quadTo(130.04f, 574f, 120f, 566f)
                quadTo(110f, 558f, 107.5f, 546.17f)
                quadTo(105f, 534.35f, 113f, 524f)
                lineTo(241f, 345f)
                quadTo(249f, 333f, 262.5f, 326.5f)
                quadTo(276f, 320f, 290f, 320f)
                lineTo(460f, 320f)
                lineTo(625f, 128f)
                quadTo(633.19f, 117.6f, 645.09f, 116.8f)
                quadTo(657f, 116f, 667f, 124f)
                quadTo(677f, 132f, 678f, 144.44f)
                quadTo(679f, 156.89f, 671f, 167f)
                lineTo(506f, 359f)
                quadTo(498f, 369f, 486f, 374.5f)
                quadTo(474f, 380f, 460f, 380f)
                lineTo(289f, 380f)
                close()
                moveTo(199f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 294f)
                lineTo(587f, 519f)
                quadTo(579f, 529f, 567.5f, 534.5f)
                quadTo(556f, 540f, 542f, 540f)
                lineTo(370f, 540f)
                lineTo(199f, 780f)
                close()
                moveTo(780f, 780f)
                close()
            }
        }.build()
        return _Elevation!!
    }

@Suppress("ObjectPropertyName")
private var _Elevation: ImageVector? = null
