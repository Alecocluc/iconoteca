package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Whatshot: ImageVector
    get() {
        if (_Whatshot != null) {
            return _Whatshot!!
        }
        _Whatshot = ImageVector.Builder(
            name = "Whatshot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(375f, 880f, 288f, 830.5f)
                quadTo(201f, 781f, 147f, 700f)
                lineTo(311f, 536f)
                lineTo(438f, 647f)
                lineTo(659f, 426f)
                lineTo(659f, 558f)
                lineTo(719f, 558f)
                lineTo(719f, 328f)
                lineTo(489f, 328f)
                lineTo(489f, 388f)
                lineTo(621f, 388f)
                lineTo(436f, 573f)
                lineTo(309f, 462f)
                lineTo(119f, 652f)
                quadTo(100f, 613f, 90f, 569.5f)
                quadTo(80f, 526f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _Whatshot!!
    }

@Suppress("ObjectPropertyName")
private var _Whatshot: ImageVector? = null
