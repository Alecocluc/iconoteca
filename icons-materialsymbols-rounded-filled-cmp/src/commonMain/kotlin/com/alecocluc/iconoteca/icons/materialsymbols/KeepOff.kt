package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeepOff: ImageVector
    get() {
        if (_KeepOff != null) {
            return _KeepOff!!
        }
        _KeepOff = ImageVector.Builder(
            name = "KeepOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(583f, 523f)
                lineTo(218f, 158f)
                quadTo(214f, 154f, 213f, 151f)
                quadTo(212f, 148f, 212f, 143f)
                quadTo(212f, 134f, 217.5f, 127f)
                quadTo(223f, 120f, 234f, 120f)
                lineTo(634f, 120f)
                quadTo(647f, 120f, 655.5f, 128.5f)
                quadTo(664f, 137f, 664f, 150f)
                quadTo(664f, 162f, 653f, 167f)
                quadTo(642f, 172f, 634f, 180f)
                lineTo(634f, 502f)
                quadTo(634f, 522f, 615.5f, 529.5f)
                quadTo(597f, 537f, 583f, 523f)
                close()
                moveTo(450f, 890f)
                lineTo(450f, 649f)
                lineTo(271f, 649f)
                quadTo(254f, 649f, 243.5f, 637f)
                quadTo(233f, 625f, 233f, 611f)
                quadTo(233f, 604f, 236f, 597f)
                quadTo(239f, 590f, 245f, 584f)
                lineTo(320f, 512f)
                lineTo(320f, 428f)
                lineTo(76f, 184f)
                quadTo(67f, 175f, 67f, 163f)
                quadTo(67f, 151f, 76f, 142f)
                quadTo(85f, 133f, 97f, 133f)
                quadTo(109f, 133f, 118f, 142f)
                lineTo(825f, 850f)
                quadTo(834f, 859f, 834f, 871f)
                quadTo(834f, 883f, 825f, 892f)
                quadTo(816f, 901f, 804f, 901f)
                quadTo(792f, 901f, 783f, 892f)
                lineTo(540f, 649f)
                lineTo(510f, 649f)
                lineTo(510f, 890f)
                quadTo(510f, 903f, 501.5f, 911.5f)
                quadTo(493f, 920f, 480f, 920f)
                quadTo(467f, 920f, 458.5f, 911.5f)
                quadTo(450f, 903f, 450f, 890f)
                close()
            }
        }.build()
        return _KeepOff!!
    }

@Suppress("ObjectPropertyName")
private var _KeepOff: ImageVector? = null
