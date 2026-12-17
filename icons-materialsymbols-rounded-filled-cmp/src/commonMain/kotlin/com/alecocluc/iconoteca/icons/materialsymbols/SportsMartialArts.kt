package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SportsMartialArts: ImageVector
    get() {
        if (_SportsMartialArts != null) {
            return _SportsMartialArts!!
        }
        _SportsMartialArts = ImageVector.Builder(
            name = "SportsMartialArts",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 496f)
                lineTo(491f, 891f)
                quadTo(490f, 903f, 481f, 911.5f)
                quadTo(472f, 920f, 458f, 920f)
                quadTo(446f, 920f, 437.5f, 911.5f)
                quadTo(429f, 903f, 428f, 891f)
                lineTo(410f, 534f)
                lineTo(247f, 440f)
                lineTo(228f, 508f)
                lineTo(291f, 619f)
                quadTo(297f, 630f, 294.5f, 641.5f)
                quadTo(292f, 653f, 281f, 659f)
                quadTo(270f, 665f, 258f, 662f)
                quadTo(246f, 659f, 240f, 648f)
                lineTo(169f, 528f)
                quadTo(166f, 523f, 165f, 517f)
                quadTo(164f, 511f, 166f, 505f)
                lineTo(209f, 353f)
                lineTo(446f, 216f)
                lineTo(355f, 125f)
                quadTo(346f, 116f, 346f, 104f)
                quadTo(346f, 92f, 355f, 83f)
                quadTo(364f, 74f, 376f, 74f)
                quadTo(388f, 74f, 397f, 83f)
                lineTo(516f, 201f)
                quadTo(527f, 212f, 525f, 226.5f)
                quadTo(523f, 241f, 510f, 249f)
                lineTo(399f, 312f)
                lineTo(484f, 381f)
                lineTo(783f, 115f)
                quadTo(791f, 108f, 802f, 108.5f)
                quadTo(813f, 109f, 822f, 118f)
                quadTo(830f, 126f, 830.5f, 136.5f)
                quadTo(831f, 147f, 823f, 155f)
                lineTo(510f, 496f)
                close()
                moveTo(193f, 283f)
                quadTo(163f, 283f, 141.5f, 261.5f)
                quadTo(120f, 240f, 120f, 210f)
                quadTo(120f, 180f, 141.5f, 158.5f)
                quadTo(163f, 137f, 193f, 137f)
                quadTo(223f, 137f, 244.5f, 158.5f)
                quadTo(266f, 180f, 266f, 210f)
                quadTo(266f, 240f, 244.5f, 261.5f)
                quadTo(223f, 283f, 193f, 283f)
                close()
            }
        }.build()
        return _SportsMartialArts!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMartialArts: ImageVector? = null
