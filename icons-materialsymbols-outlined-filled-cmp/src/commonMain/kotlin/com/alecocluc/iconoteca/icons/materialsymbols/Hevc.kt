package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Hevc: ImageVector
    get() {
        if (_Hevc != null) {
            return _Hevc!!
        }
        _Hevc = ImageVector.Builder(
            name = "Hevc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(168f, 360f)
                lineTo(168f, 447f)
                lineTo(223f, 447f)
                lineTo(223f, 360f)
                lineTo(271f, 360f)
                lineTo(271f, 600f)
                lineTo(223f, 600f)
                lineTo(223f, 495f)
                lineTo(168f, 495f)
                lineTo(168f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(324f, 600f)
                lineTo(324f, 360f)
                lineTo(452f, 360f)
                lineTo(452f, 408f)
                lineTo(372f, 408f)
                lineTo(372f, 447f)
                lineTo(452f, 447f)
                lineTo(452f, 495f)
                lineTo(372f, 495f)
                lineTo(372f, 552f)
                lineTo(452f, 552f)
                lineTo(452f, 600f)
                lineTo(324f, 600f)
                close()
                moveTo(531f, 600f)
                lineTo(486f, 360f)
                lineTo(535f, 360f)
                lineTo(571f, 551f)
                lineTo(606f, 360f)
                lineTo(655f, 360f)
                lineTo(610f, 600f)
                lineTo(531f, 600f)
                close()
                moveTo(723f, 600f)
                quadTo(708f, 600f, 698.5f, 590.5f)
                quadTo(689f, 581f, 689f, 566f)
                lineTo(689f, 394f)
                quadTo(689f, 379f, 698.5f, 369.5f)
                quadTo(708f, 360f, 723f, 360f)
                lineTo(806f, 360f)
                quadTo(821f, 360f, 830.5f, 369.5f)
                quadTo(840f, 379f, 840f, 394f)
                lineTo(840f, 435f)
                lineTo(792f, 435f)
                lineTo(792f, 408f)
                lineTo(737f, 408f)
                lineTo(737f, 552f)
                lineTo(792f, 552f)
                lineTo(792f, 532f)
                lineTo(840f, 532f)
                lineTo(840f, 566f)
                quadTo(840f, 581f, 830.5f, 590.5f)
                quadTo(821f, 600f, 806f, 600f)
                lineTo(723f, 600f)
                close()
            }
        }.build()
        return _Hevc!!
    }

@Suppress("ObjectPropertyName")
private var _Hevc: ImageVector? = null
