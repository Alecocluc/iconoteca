package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LocalTaxi: ImageVector
    get() {
        if (_LocalTaxi != null) {
            return _LocalTaxi!!
        }
        _LocalTaxi = ImageVector.Builder(
            name = "LocalTaxi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 756f)
                lineTo(200f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 486f)
                lineTo(215f, 200f)
                lineTo(375f, 200f)
                lineTo(375f, 125f)
                lineTo(587f, 125f)
                lineTo(587f, 200f)
                lineTo(745f, 200f)
                lineTo(840f, 486f)
                lineTo(840f, 840f)
                lineTo(759f, 840f)
                lineTo(759f, 756f)
                lineTo(200f, 756f)
                close()
                moveTo(203f, 426f)
                lineTo(757f, 426f)
                lineTo(702f, 260f)
                lineTo(258f, 260f)
                lineTo(203f, 426f)
                close()
                moveTo(180f, 486f)
                lineTo(180f, 696f)
                lineTo(180f, 486f)
                close()
                moveTo(285.76f, 646f)
                quadTo(309f, 646f, 324.5f, 630.25f)
                quadTo(340f, 614.5f, 340f, 592f)
                quadTo(340f, 568.67f, 324.25f, 552.33f)
                quadTo(308.5f, 536f, 286f, 536f)
                quadTo(262.67f, 536f, 246.33f, 552.26f)
                quadTo(230f, 568.53f, 230f, 591.76f)
                quadTo(230f, 615f, 246.26f, 630.5f)
                quadTo(262.53f, 646f, 285.76f, 646f)
                close()
                moveTo(675f, 646f)
                quadTo(698.33f, 646f, 714.67f, 630.25f)
                quadTo(731f, 614.5f, 731f, 592f)
                quadTo(731f, 568.67f, 714.74f, 552.33f)
                quadTo(698.47f, 536f, 675.24f, 536f)
                quadTo(652f, 536f, 636.5f, 552.26f)
                quadTo(621f, 568.53f, 621f, 591.76f)
                quadTo(621f, 615f, 636.75f, 630.5f)
                quadTo(652.5f, 646f, 675f, 646f)
                close()
                moveTo(180f, 696f)
                lineTo(780f, 696f)
                lineTo(780f, 486f)
                lineTo(180f, 486f)
                lineTo(180f, 696f)
                close()
            }
        }.build()
        return _LocalTaxi!!
    }

@Suppress("ObjectPropertyName")
private var _LocalTaxi: ImageVector? = null
