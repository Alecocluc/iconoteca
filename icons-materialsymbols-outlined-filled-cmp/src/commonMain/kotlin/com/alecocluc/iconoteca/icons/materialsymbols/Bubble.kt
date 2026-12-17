package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Bubble: ImageVector
    get() {
        if (_Bubble != null) {
            return _Bubble!!
        }
        _Bubble = ImageVector.Builder(
            name = "Bubble",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(620.5f, 148f)
                quadTo(686f, 176f, 735f, 225f)
                quadTo(784f, 274f, 812f, 339.5f)
                quadTo(840f, 405f, 840f, 480f)
                quadTo(840f, 555f, 812f, 620.5f)
                quadTo(784f, 686f, 735f, 735f)
                quadTo(686f, 784f, 620.5f, 812f)
                quadTo(555f, 840f, 480f, 840f)
                quadTo(431f, 840f, 382f, 829.5f)
                quadTo(333f, 819f, 296f, 790f)
                lineTo(339f, 747f)
                quadTo(363f, 764f, 402.5f, 772f)
                quadTo(442f, 780f, 480f, 780f)
                quadTo(607f, 780f, 693.5f, 693.5f)
                quadTo(780f, 607f, 780f, 480f)
                quadTo(780f, 353f, 693.5f, 266.5f)
                quadTo(607f, 180f, 480f, 180f)
                quadTo(353f, 180f, 266.5f, 266.5f)
                quadTo(180f, 353f, 180f, 480f)
                quadTo(180f, 519f, 187.5f, 552.5f)
                quadTo(195f, 586f, 211f, 621f)
                lineTo(166f, 666f)
                quadTo(146f, 634f, 133f, 585f)
                quadTo(120f, 536f, 120f, 480f)
                quadTo(120f, 405f, 148f, 339.5f)
                quadTo(176f, 274f, 225f, 225f)
                quadTo(274f, 176f, 339.5f, 148f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(555f, 120f, 620.5f, 148f)
                close()
                moveTo(535f, 639f)
                lineTo(535f, 468f)
                lineTo(163f, 840f)
                lineTo(120f, 797f)
                lineTo(492f, 425f)
                lineTo(321f, 425f)
                lineTo(321f, 365f)
                lineTo(595f, 365f)
                lineTo(595f, 639f)
                lineTo(535f, 639f)
                close()
            }
        }.build()
        return _Bubble!!
    }

@Suppress("ObjectPropertyName")
private var _Bubble: ImageVector? = null
