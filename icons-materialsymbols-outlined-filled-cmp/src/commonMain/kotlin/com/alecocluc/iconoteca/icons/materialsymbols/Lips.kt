package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Lips: ImageVector
    get() {
        if (_Lips != null) {
            return _Lips!!
        }
        _Lips = ImageVector.Builder(
            name = "Lips",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(473f, 760f)
                quadTo(327f, 760f, 210f, 671f)
                quadTo(93f, 582f, 43f, 445f)
                quadTo(150f, 483f, 258.5f, 513f)
                quadTo(367f, 543f, 481f, 543f)
                quadTo(592f, 543f, 698f, 515f)
                quadTo(804f, 487f, 908f, 448f)
                quadTo(857f, 589f, 743.5f, 674.5f)
                quadTo(630f, 760f, 489f, 760f)
                lineTo(473f, 760f)
                close()
                moveTo(482f, 496f)
                quadTo(375f, 496f, 272.5f, 470f)
                quadTo(170f, 444f, 73f, 400f)
                lineTo(261f, 221f)
                quadTo(274f, 209f, 290f, 203f)
                quadTo(306f, 197f, 323f, 197f)
                quadTo(336f, 197f, 349f, 200f)
                quadTo(362f, 203f, 373f, 211f)
                lineTo(481f, 282f)
                lineTo(589f, 212f)
                quadTo(600f, 204f, 612.5f, 200.5f)
                quadTo(625f, 197f, 638f, 197f)
                quadTo(655f, 197f, 670f, 203f)
                quadTo(685f, 209f, 698f, 220f)
                lineTo(895f, 396f)
                quadTo(796f, 440f, 693.5f, 468f)
                quadTo(591f, 496f, 482f, 496f)
                close()
            }
        }.build()
        return _Lips!!
    }

@Suppress("ObjectPropertyName")
private var _Lips: ImageVector? = null
