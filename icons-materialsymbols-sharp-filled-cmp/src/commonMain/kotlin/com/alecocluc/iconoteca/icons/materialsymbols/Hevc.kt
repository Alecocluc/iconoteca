package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Hevc: ImageVector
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
                moveTo(689f, 600f)
                lineTo(689f, 360f)
                lineTo(840f, 360f)
                lineTo(840f, 435f)
                lineTo(792f, 435f)
                lineTo(792f, 408f)
                lineTo(737f, 408f)
                lineTo(737f, 552f)
                lineTo(792f, 552f)
                lineTo(792f, 532f)
                lineTo(840f, 532f)
                lineTo(840f, 600f)
                lineTo(689f, 600f)
                close()
            }
        }.build()
        return _Hevc!!
    }

@Suppress("ObjectPropertyName")
private var _Hevc: ImageVector? = null
