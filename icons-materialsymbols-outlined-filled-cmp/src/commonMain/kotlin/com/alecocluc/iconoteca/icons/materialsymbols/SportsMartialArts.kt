package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsMartialArts: ImageVector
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
                moveTo(429f, 920f)
                lineTo(410f, 534f)
                lineTo(247f, 440f)
                lineTo(228f, 508f)
                lineTo(306f, 644f)
                lineTo(255f, 674f)
                lineTo(163f, 517f)
                lineTo(209f, 353f)
                lineTo(446f, 216f)
                lineTo(334f, 104f)
                lineTo(376f, 62f)
                lineTo(544f, 229f)
                lineTo(399f, 312f)
                lineTo(484f, 381f)
                lineTo(802f, 98f)
                lineTo(840f, 136f)
                lineTo(510f, 496f)
                lineTo(490f, 920f)
                lineTo(429f, 920f)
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
