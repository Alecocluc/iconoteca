package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SwapVert: ImageVector
    get() {
        if (_SwapVert != null) {
            return _SwapVert!!
        }
        _SwapVert = ImageVector.Builder(
            name = "SwapVert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(331.5f, 501.5f)
                quadTo(323f, 493f, 323f, 480f)
                lineTo(323f, 194f)
                lineTo(223f, 294f)
                quadTo(214f, 303f, 202f, 303f)
                quadTo(190f, 303f, 181f, 294f)
                quadTo(172f, 285f, 172f, 273f)
                quadTo(172f, 261f, 181f, 252f)
                lineTo(332f, 101f)
                quadTo(337f, 96f, 342f, 94f)
                quadTo(347f, 92f, 353f, 92f)
                quadTo(359f, 92f, 364f, 94f)
                quadTo(369f, 96f, 374f, 101f)
                lineTo(525f, 252f)
                quadTo(534f, 261f, 534f, 273f)
                quadTo(534f, 285f, 525f, 294f)
                quadTo(516f, 303f, 504f, 303f)
                quadTo(492f, 303f, 483f, 294f)
                lineTo(383f, 194f)
                lineTo(383f, 480f)
                quadTo(383f, 493f, 374.5f, 501.5f)
                quadTo(366f, 510f, 353f, 510f)
                quadTo(340f, 510f, 331.5f, 501.5f)
                close()
                moveTo(596f, 866f)
                quadTo(591f, 864f, 586f, 859f)
                lineTo(435f, 708f)
                quadTo(426f, 699f, 426f, 687f)
                quadTo(426f, 675f, 435f, 666f)
                quadTo(444f, 657f, 456f, 657f)
                quadTo(468f, 657f, 477f, 666f)
                lineTo(577f, 766f)
                lineTo(577f, 480f)
                quadTo(577f, 467f, 585.5f, 458.5f)
                quadTo(594f, 450f, 607f, 450f)
                quadTo(620f, 450f, 628.5f, 458.5f)
                quadTo(637f, 467f, 637f, 480f)
                lineTo(637f, 766f)
                lineTo(737f, 666f)
                quadTo(746f, 657f, 758f, 657f)
                quadTo(770f, 657f, 779f, 666f)
                quadTo(788f, 675f, 788f, 687f)
                quadTo(788f, 699f, 779f, 708f)
                lineTo(628f, 859f)
                quadTo(623f, 864f, 618f, 866f)
                quadTo(613f, 868f, 607f, 868f)
                quadTo(601f, 868f, 596f, 866f)
                close()
            }
        }.build()
        return _SwapVert!!
    }

@Suppress("ObjectPropertyName")
private var _SwapVert: ImageVector? = null
