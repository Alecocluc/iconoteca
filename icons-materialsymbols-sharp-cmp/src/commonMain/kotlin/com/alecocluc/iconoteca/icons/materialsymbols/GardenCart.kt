package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.GardenCart: ImageVector
    get() {
        if (_GardenCart != null) {
            return _GardenCart!!
        }
        _GardenCart = ImageVector.Builder(
            name = "GardenCart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(475f, 617f)
                lineTo(326f, 840f)
                lineTo(200f, 840f)
                lineTo(200f, 376f)
                lineTo(119f, 180f)
                lineTo(40f, 180f)
                lineTo(40f, 120f)
                lineTo(159f, 120f)
                lineTo(226f, 280f)
                lineTo(903f, 280f)
                lineTo(756f, 570f)
                quadTo(807f, 576f, 841f, 613.97f)
                quadTo(875f, 651.94f, 875f, 703.53f)
                quadTo(875f, 760f, 835.93f, 799.5f)
                quadTo(796.86f, 839f, 740.91f, 839f)
                quadTo(684f, 839f, 645f, 799.46f)
                quadTo(606f, 759.93f, 606f, 704f)
                quadTo(606f, 684f, 611.5f, 665f)
                quadTo(617f, 646f, 628f, 630f)
                lineTo(475f, 617f)
                close()
                moveTo(686f, 576f)
                lineTo(806f, 340f)
                lineTo(250f, 340f)
                lineTo(335f, 544f)
                lineTo(686f, 576f)
                close()
                moveTo(260f, 779f)
                lineTo(294f, 779f)
                lineTo(407f, 611f)
                lineTo(293f, 602f)
                lineTo(260f, 521f)
                lineTo(260f, 779f)
                close()
                moveTo(739.65f, 775f)
                quadTo(772f, 775f, 793.5f, 753.23f)
                quadTo(815f, 731.45f, 815f, 700.35f)
                quadTo(815f, 668f, 793.75f, 646.5f)
                quadTo(772.5f, 625f, 740f, 625f)
                quadTo(708.75f, 625f, 686.88f, 646.25f)
                quadTo(665f, 667.5f, 665f, 700f)
                quadTo(665f, 731.25f, 686.77f, 753.12f)
                quadTo(708.55f, 775f, 739.65f, 775f)
                close()
                moveTo(686f, 576f)
                lineTo(335f, 544f)
                lineTo(686f, 576f)
                close()
            }
        }.build()
        return _GardenCart!!
    }

@Suppress("ObjectPropertyName")
private var _GardenCart: ImageVector? = null
