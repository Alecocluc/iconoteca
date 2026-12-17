package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Wifi2Bar: ImageVector
    get() {
        if (_Wifi2Bar != null) {
            return _Wifi2Bar!!
        }
        _Wifi2Bar = ImageVector.Builder(
            name = "Wifi2Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(417f, 806f)
                quadTo(390f, 779f, 390f, 743f)
                quadTo(390f, 707f, 417f, 680f)
                quadTo(444f, 653f, 480f, 653f)
                quadTo(516f, 653f, 543f, 680f)
                quadTo(570f, 707f, 570f, 743f)
                quadTo(570f, 779f, 543f, 806f)
                quadTo(516f, 833f, 480f, 833f)
                quadTo(444f, 833f, 417f, 806f)
                close()
                moveTo(480f, 490f)
                quadTo(426f, 490f, 372.5f, 509f)
                quadTo(319f, 528f, 266f, 572f)
                quadTo(251f, 584f, 233f, 585f)
                quadTo(215f, 586f, 201f, 572f)
                quadTo(187f, 558f, 188f, 539.5f)
                quadTo(189f, 521f, 203f, 509f)
                quadTo(266f, 455f, 334f, 427.5f)
                quadTo(402f, 400f, 480f, 400f)
                quadTo(558f, 400f, 626f, 427.5f)
                quadTo(694f, 455f, 757f, 509f)
                quadTo(771f, 521f, 772f, 539.5f)
                quadTo(773f, 558f, 759f, 572f)
                quadTo(745f, 586f, 727f, 585f)
                quadTo(709f, 584f, 694f, 572f)
                quadTo(641f, 528f, 587.5f, 509f)
                quadTo(534f, 490f, 480f, 490f)
                close()
            }
        }.build()
        return _Wifi2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi2Bar: ImageVector? = null
