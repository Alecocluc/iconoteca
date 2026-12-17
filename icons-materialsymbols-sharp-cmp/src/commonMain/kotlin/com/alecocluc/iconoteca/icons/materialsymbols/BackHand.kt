package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BackHand: ImageVector
    get() {
        if (_BackHand != null) {
            return _BackHand!!
        }
        _BackHand = ImageVector.Builder(
            name = "BackHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(507f, 920f)
                quadTo(414f, 920f, 335.5f, 872.5f)
                quadTo(257f, 825f, 209f, 745f)
                lineTo(60f, 497f)
                lineTo(117f, 440f)
                lineTo(280f, 561f)
                lineTo(280f, 120f)
                lineTo(340f, 120f)
                lineTo(340f, 678f)
                lineTo(161f, 546f)
                lineTo(259f, 710f)
                quadTo(297f, 779f, 363f, 819.5f)
                quadTo(429f, 860f, 507f, 860f)
                quadTo(620.38f, 860f, 700.19f, 782f)
                quadTo(780f, 704f, 780f, 592f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 592f)
                quadTo(840f, 729f, 742.5f, 824.5f)
                quadTo(645f, 920f, 507f, 920f)
                close()
                moveTo(447f, 470f)
                lineTo(447f, 40f)
                lineTo(507f, 40f)
                lineTo(507f, 470f)
                lineTo(447f, 470f)
                close()
                moveTo(614f, 470f)
                lineTo(614f, 80f)
                lineTo(674f, 80f)
                lineTo(674f, 470f)
                lineTo(614f, 470f)
                close()
                moveTo(471f, 665f)
                close()
            }
        }.build()
        return _BackHand!!
    }

@Suppress("ObjectPropertyName")
private var _BackHand: ImageVector? = null
