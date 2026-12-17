package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidWifi3Bar: ImageVector
    get() {
        if (_AndroidWifi3Bar != null) {
            return _AndroidWifi3Bar!!
        }
        _AndroidWifi3Bar = ImageVector.Builder(
            name = "AndroidWifi3Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(114f, 415f)
                lineTo(36f, 336f)
                quadTo(127f, 251f, 241f, 206f)
                quadTo(355f, 161f, 480f, 161f)
                quadTo(605f, 161f, 719f, 206f)
                quadTo(833f, 251f, 924f, 336f)
                lineTo(846f, 415f)
                quadTo(771f, 346f, 676.5f, 309f)
                quadTo(582f, 272f, 480f, 272f)
                quadTo(378f, 272f, 283.5f, 309f)
                quadTo(189f, 346f, 114f, 415f)
                close()
                moveTo(284f, 587f)
                lineTo(213f, 515f)
                quadTo(269f, 466f, 337.5f, 440f)
                quadTo(406f, 414f, 480f, 414f)
                quadTo(554f, 414f, 622.5f, 440f)
                quadTo(691f, 466f, 747f, 515f)
                lineTo(676f, 587f)
                quadTo(634f, 552f, 584f, 534f)
                quadTo(534f, 516f, 480f, 516f)
                quadTo(426f, 516f, 376f, 534f)
                quadTo(326f, 552f, 284f, 587f)
                close()
                moveTo(430.5f, 778.5f)
                quadTo(410f, 758f, 410f, 729f)
                quadTo(410f, 700f, 430.5f, 679.5f)
                quadTo(451f, 659f, 480f, 659f)
                quadTo(509f, 659f, 529.5f, 679.5f)
                quadTo(550f, 700f, 550f, 729f)
                quadTo(550f, 758f, 529.5f, 778.5f)
                quadTo(509f, 799f, 480f, 799f)
                quadTo(451f, 799f, 430.5f, 778.5f)
                close()
            }
        }.build()
        return _AndroidWifi3Bar!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidWifi3Bar: ImageVector? = null
