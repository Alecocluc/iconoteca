package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Motorcycle: ImageVector
    get() {
        if (_Motorcycle != null) {
            return _Motorcycle!!
        }
        _Motorcycle = ImageVector.Builder(
            name = "Motorcycle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 760f)
                quadTo(117f, 760f, 58.5f, 701.5f)
                quadTo(0f, 643f, 0f, 560f)
                quadTo(0f, 477f, 58.5f, 418.5f)
                quadTo(117f, 360f, 200f, 360f)
                lineTo(674f, 360f)
                lineTo(574f, 260f)
                lineTo(453f, 260f)
                quadTo(440.25f, 260f, 431.63f, 251.32f)
                quadTo(423f, 242.65f, 423f, 229.82f)
                quadTo(423f, 217f, 431.63f, 208.5f)
                quadTo(440.25f, 200f, 453f, 200f)
                lineTo(574f, 200f)
                quadTo(586.44f, 200f, 597.72f, 205f)
                quadTo(609f, 210f, 617f, 218f)
                lineTo(759f, 360f)
                quadTo(849f, 360f, 904.5f, 421f)
                quadTo(960f, 482f, 960f, 560f)
                quadTo(960f, 643f, 901.5f, 701.5f)
                quadTo(843f, 760f, 760f, 760f)
                quadTo(677f, 760f, 618.5f, 701.5f)
                quadTo(560f, 643f, 560f, 560f)
                quadTo(560f, 542f, 562.5f, 524.5f)
                quadTo(565f, 507f, 572f, 490f)
                lineTo(471f, 591f)
                quadTo(466f, 596f, 460.78f, 598f)
                quadTo(455.57f, 600f, 450f, 600f)
                lineTo(396f, 600f)
                quadTo(382f, 670f, 327f, 715f)
                quadTo(272f, 760f, 200f, 760f)
                close()
                moveTo(759.76f, 700f)
                quadTo(818f, 700f, 859f, 659.24f)
                quadTo(900f, 618.47f, 900f, 560.24f)
                quadTo(900f, 502f, 859.24f, 461f)
                quadTo(818.47f, 420f, 760.24f, 420f)
                quadTo(702f, 420f, 661f, 460.76f)
                quadTo(620f, 501.53f, 620f, 559.76f)
                quadTo(620f, 618f, 660.76f, 659f)
                quadTo(701.53f, 700f, 759.76f, 700f)
                close()
                moveTo(200f, 700f)
                quadTo(245f, 700f, 284f, 672f)
                quadTo(323f, 644f, 337f, 590f)
                lineTo(250f, 590f)
                quadTo(237.25f, 590f, 228.63f, 581.32f)
                quadTo(220f, 572.65f, 220f, 559.82f)
                quadTo(220f, 547f, 228.63f, 538.5f)
                quadTo(237.25f, 530f, 250f, 530f)
                lineTo(337f, 530f)
                quadTo(323f, 476f, 284f, 448f)
                quadTo(245f, 420f, 200f, 420f)
                quadTo(141.67f, 420f, 100.83f, 460.76f)
                quadTo(60f, 501.53f, 60f, 559.76f)
                quadTo(60f, 618f, 100.83f, 659f)
                quadTo(141.67f, 700f, 200f, 700f)
                close()
            }
        }.build()
        return _Motorcycle!!
    }

@Suppress("ObjectPropertyName")
private var _Motorcycle: ImageVector? = null
