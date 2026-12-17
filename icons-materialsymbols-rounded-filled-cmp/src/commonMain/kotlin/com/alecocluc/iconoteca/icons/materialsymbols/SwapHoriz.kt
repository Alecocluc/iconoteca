package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SwapHoriz: ImageVector
    get() {
        if (_SwapHoriz != null) {
            return _SwapHoriz!!
        }
        _SwapHoriz = ImageVector.Builder(
            name = "SwapHoriz",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(194f, 637f)
                lineTo(294f, 737f)
                quadTo(303f, 746f, 303f, 758f)
                quadTo(303f, 770f, 294f, 779f)
                quadTo(285f, 788f, 273f, 788f)
                quadTo(261f, 788f, 252f, 779f)
                lineTo(101f, 628f)
                quadTo(96f, 623f, 94f, 618f)
                quadTo(92f, 613f, 92f, 607f)
                quadTo(92f, 601f, 94f, 596f)
                quadTo(96f, 591f, 101f, 586f)
                lineTo(252f, 435f)
                quadTo(261f, 426f, 273f, 426f)
                quadTo(285f, 426f, 294f, 435f)
                quadTo(303f, 444f, 303f, 456f)
                quadTo(303f, 468f, 294f, 477f)
                lineTo(194f, 577f)
                lineTo(480f, 577f)
                quadTo(493f, 577f, 501.5f, 585.5f)
                quadTo(510f, 594f, 510f, 607f)
                quadTo(510f, 620f, 501.5f, 628.5f)
                quadTo(493f, 637f, 480f, 637f)
                lineTo(194f, 637f)
                close()
                moveTo(766f, 383f)
                lineTo(480f, 383f)
                quadTo(467f, 383f, 458.5f, 374.5f)
                quadTo(450f, 366f, 450f, 353f)
                quadTo(450f, 340f, 458.5f, 331.5f)
                quadTo(467f, 323f, 480f, 323f)
                lineTo(766f, 323f)
                lineTo(666f, 223f)
                quadTo(657f, 214f, 657f, 202f)
                quadTo(657f, 190f, 666f, 181f)
                quadTo(675f, 172f, 687f, 172f)
                quadTo(699f, 172f, 708f, 181f)
                lineTo(859f, 332f)
                quadTo(864f, 337f, 866f, 342f)
                quadTo(868f, 347f, 868f, 353f)
                quadTo(868f, 359f, 866f, 364f)
                quadTo(864f, 369f, 859f, 374f)
                lineTo(708f, 525f)
                quadTo(699f, 534f, 687f, 534f)
                quadTo(675f, 534f, 666f, 525f)
                quadTo(657f, 516f, 657f, 504f)
                quadTo(657f, 492f, 666f, 483f)
                lineTo(766f, 383f)
                close()
            }
        }.build()
        return _SwapHoriz!!
    }

@Suppress("ObjectPropertyName")
private var _SwapHoriz: ImageVector? = null
