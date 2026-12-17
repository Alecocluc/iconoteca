package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Lips: ImageVector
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
                moveTo(482f, 496f)
                quadTo(382f, 496f, 286.5f, 473.5f)
                quadTo(191f, 451f, 99f, 412f)
                quadTo(90f, 408f, 87.5f, 398f)
                quadTo(85f, 388f, 93f, 381f)
                lineTo(261f, 221f)
                quadTo(274f, 209f, 290f, 203f)
                quadTo(306f, 197f, 323f, 197f)
                quadTo(336f, 197f, 349f, 200f)
                quadTo(362f, 203f, 373f, 211f)
                lineTo(464f, 271f)
                quadTo(472f, 276f, 480.5f, 276f)
                quadTo(489f, 276f, 497f, 271f)
                lineTo(589f, 212f)
                quadTo(600f, 204f, 612.5f, 200.5f)
                quadTo(625f, 197f, 638f, 197f)
                quadTo(655f, 197f, 670f, 203f)
                quadTo(685f, 209f, 698f, 220f)
                lineTo(874f, 377f)
                quadTo(882f, 384f, 880f, 394f)
                quadTo(878f, 404f, 868f, 408f)
                quadTo(775f, 447f, 679f, 471.5f)
                quadTo(583f, 496f, 482f, 496f)
                close()
                moveTo(473f, 760f)
                quadTo(336f, 760f, 224.5f, 681.5f)
                quadTo(113f, 603f, 57f, 479f)
                quadTo(52f, 469f, 59f, 461f)
                quadTo(66f, 453f, 77f, 457f)
                quadTo(176f, 492f, 276f, 517.5f)
                quadTo(376f, 543f, 481f, 543f)
                quadTo(584f, 543f, 681.5f, 519.5f)
                quadTo(779f, 496f, 875f, 461f)
                quadTo(885f, 457f, 892f, 464.5f)
                quadTo(899f, 472f, 895f, 482f)
                quadTo(839f, 609f, 730f, 684.5f)
                quadTo(621f, 760f, 489f, 760f)
                lineTo(473f, 760f)
                close()
            }
        }.build()
        return _Lips!!
    }

@Suppress("ObjectPropertyName")
private var _Lips: ImageVector? = null
