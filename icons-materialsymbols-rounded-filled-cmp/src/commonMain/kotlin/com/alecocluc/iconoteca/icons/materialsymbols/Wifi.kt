package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Wifi: ImageVector
    get() {
        if (_Wifi != null) {
            return _Wifi!!
        }
        _Wifi = ImageVector.Builder(
            name = "Wifi",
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
                moveTo(626f, 427.5f)
                quadTo(694f, 455f, 757f, 509f)
                quadTo(771f, 521f, 772f, 539.5f)
                quadTo(773f, 558f, 759f, 572f)
                quadTo(745f, 586f, 727f, 585f)
                quadTo(709f, 584f, 694f, 572f)
                quadTo(641f, 528f, 587.5f, 509f)
                quadTo(534f, 490f, 480f, 490f)
                quadTo(426f, 490f, 372.5f, 509f)
                quadTo(319f, 528f, 266f, 572f)
                quadTo(251f, 584f, 233f, 585f)
                quadTo(215f, 586f, 201f, 572f)
                quadTo(187f, 558f, 188f, 539.5f)
                quadTo(189f, 521f, 203f, 509f)
                quadTo(266f, 455f, 334f, 427.5f)
                quadTo(402f, 400f, 480f, 400f)
                quadTo(558f, 400f, 626f, 427.5f)
                close()
                moveTo(721.5f, 208.5f)
                quadTo(835f, 257f, 926f, 338f)
                quadTo(940f, 351f, 941.5f, 369.5f)
                quadTo(943f, 388f, 929f, 402f)
                quadTo(915f, 416f, 895.5f, 415.5f)
                quadTo(876f, 415f, 861f, 402f)
                quadTo(778f, 332f, 683f, 291f)
                quadTo(588f, 250f, 480f, 250f)
                quadTo(372f, 250f, 277f, 291f)
                quadTo(182f, 332f, 99f, 402f)
                quadTo(84f, 415f, 65f, 415.5f)
                quadTo(46f, 416f, 32f, 402f)
                quadTo(18f, 388f, 19f, 369.5f)
                quadTo(20f, 351f, 34f, 338f)
                quadTo(125f, 257f, 238.5f, 208.5f)
                quadTo(352f, 160f, 480f, 160f)
                quadTo(608f, 160f, 721.5f, 208.5f)
                close()
            }
        }.build()
        return _Wifi!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi: ImageVector? = null
