package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Emergency: ImageVector
    get() {
        if (_Emergency != null) {
            return _Emergency!!
        }
        _Emergency = ImageVector.Builder(
            name = "Emergency",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(426f, 770f)
                lineTo(426f, 574f)
                lineTo(256f, 672f)
                quadTo(236f, 683f, 215f, 678f)
                quadTo(194f, 673f, 183f, 653f)
                quadTo(172f, 633f, 177f, 611.5f)
                quadTo(182f, 590f, 202f, 579f)
                lineTo(372f, 480f)
                lineTo(203f, 382f)
                quadTo(183f, 371f, 177.5f, 349.5f)
                quadTo(172f, 328f, 183f, 308f)
                quadTo(194f, 288f, 215f, 283f)
                quadTo(236f, 278f, 256f, 289f)
                lineTo(426f, 387f)
                lineTo(426f, 190f)
                quadTo(426f, 167f, 441.5f, 151.5f)
                quadTo(457f, 136f, 480f, 136f)
                quadTo(503f, 136f, 518.5f, 151.5f)
                quadTo(534f, 167f, 534f, 190f)
                lineTo(534f, 387f)
                lineTo(704f, 289f)
                quadTo(724f, 278f, 745f, 283f)
                quadTo(766f, 288f, 777f, 308f)
                quadTo(788f, 328f, 782.5f, 349.5f)
                quadTo(777f, 371f, 757f, 382f)
                lineTo(588f, 480f)
                lineTo(758f, 579f)
                quadTo(778f, 590f, 783f, 611.5f)
                quadTo(788f, 633f, 777f, 653f)
                quadTo(766f, 673f, 745f, 678f)
                quadTo(724f, 683f, 704f, 672f)
                lineTo(534f, 574f)
                lineTo(534f, 770f)
                quadTo(534f, 793f, 518.5f, 808.5f)
                quadTo(503f, 824f, 480f, 824f)
                quadTo(457f, 824f, 441.5f, 808.5f)
                quadTo(426f, 793f, 426f, 770f)
                close()
            }
        }.build()
        return _Emergency!!
    }

@Suppress("ObjectPropertyName")
private var _Emergency: ImageVector? = null
