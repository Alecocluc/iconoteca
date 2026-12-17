package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WrongLocation: ImageVector
    get() {
        if (_WrongLocation != null) {
            return _WrongLocation!!
        }
        _WrongLocation = ImageVector.Builder(
            name = "WrongLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(529.5f, 449.5f)
                quadTo(550f, 429f, 550f, 400f)
                quadTo(550f, 371f, 529.5f, 350.5f)
                quadTo(509f, 330f, 480f, 330f)
                quadTo(451f, 330f, 430.5f, 350.5f)
                quadTo(410f, 371f, 410f, 400f)
                quadTo(410f, 429f, 430.5f, 449.5f)
                quadTo(451f, 470f, 480f, 470f)
                quadTo(509f, 470f, 529.5f, 449.5f)
                close()
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(503f, 80f, 526f, 83f)
                quadTo(549f, 86f, 571f, 93f)
                lineTo(660f, 182f)
                lineTo(576f, 266f)
                lineTo(675f, 365f)
                lineTo(759f, 281f)
                lineTo(786f, 308f)
                quadTo(792f, 338f, 796f, 358.5f)
                quadTo(800f, 379f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
                moveTo(675f, 308f)
                lineTo(633f, 266f)
                lineTo(717f, 182f)
                lineTo(633f, 98f)
                lineTo(675f, 56f)
                lineTo(759f, 140f)
                lineTo(843f, 56f)
                lineTo(885f, 98f)
                lineTo(801f, 182f)
                lineTo(885f, 266f)
                lineTo(843f, 308f)
                lineTo(759f, 224f)
                lineTo(675f, 308f)
                close()
            }
        }.build()
        return _WrongLocation!!
    }

@Suppress("ObjectPropertyName")
private var _WrongLocation: ImageVector? = null
