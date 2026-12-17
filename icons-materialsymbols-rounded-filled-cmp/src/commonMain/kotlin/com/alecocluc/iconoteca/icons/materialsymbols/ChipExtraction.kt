package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChipExtraction: ImageVector
    get() {
        if (_ChipExtraction != null) {
            return _ChipExtraction!!
        }
        _ChipExtraction = ImageVector.Builder(
            name = "ChipExtraction",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(257.5f, 681f)
                quadTo(335f, 767f, 451f, 778f)
                quadTo(463f, 780f, 471.5f, 788.5f)
                quadTo(480f, 797f, 480f, 809f)
                quadTo(480f, 823f, 468f, 831f)
                quadTo(456f, 839f, 441f, 837f)
                quadTo(303f, 822f, 211.5f, 720f)
                quadTo(120f, 618f, 120f, 479f)
                quadTo(120f, 340f, 211.5f, 238f)
                quadTo(303f, 136f, 441f, 121f)
                quadTo(456f, 119f, 468f, 127f)
                quadTo(480f, 135f, 480f, 149f)
                quadTo(480f, 161f, 471.5f, 169.5f)
                quadTo(463f, 178f, 451f, 180f)
                quadTo(335f, 191f, 257.5f, 277f)
                quadTo(180f, 363f, 180f, 479f)
                quadTo(180f, 595f, 257.5f, 681f)
                close()
                moveTo(724f, 510f)
                lineTo(390f, 510f)
                quadTo(377f, 510f, 368.5f, 501.5f)
                quadTo(360f, 493f, 360f, 480f)
                quadTo(360f, 467f, 368.5f, 458.5f)
                quadTo(377f, 450f, 390f, 450f)
                lineTo(724f, 450f)
                lineTo(632f, 357f)
                quadTo(623f, 348f, 623f, 336f)
                quadTo(623f, 324f, 632f, 315f)
                quadTo(641f, 306f, 653f, 306f)
                quadTo(665f, 306f, 674f, 315f)
                lineTo(818f, 459f)
                quadTo(827f, 468f, 827f, 480f)
                quadTo(827f, 492f, 818f, 501f)
                lineTo(674f, 645f)
                quadTo(665f, 654f, 653f, 653.5f)
                quadTo(641f, 653f, 632f, 644f)
                quadTo(623f, 635f, 623f, 623f)
                quadTo(623f, 611f, 632f, 602f)
                lineTo(724f, 510f)
                close()
            }
        }.build()
        return _ChipExtraction!!
    }

@Suppress("ObjectPropertyName")
private var _ChipExtraction: ImageVector? = null
