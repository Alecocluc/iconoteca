package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Cadence: ImageVector
    get() {
        if (_Cadence != null) {
            return _Cadence!!
        }
        _Cadence = ImageVector.Builder(
            name = "Cadence",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 285f)
                lineTo(510f, 285f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(284f, 716f)
                lineTo(284f, 408f)
                lineTo(344f, 408f)
                lineTo(344f, 716f)
                lineTo(284f, 716f)
                close()
                moveTo(615f, 716f)
                lineTo(615f, 408f)
                lineTo(675f, 408f)
                lineTo(675f, 716f)
                lineTo(615f, 716f)
                close()
                moveTo(120f, 592f)
                lineTo(120f, 532f)
                lineTo(180f, 532f)
                lineTo(180f, 592f)
                lineTo(120f, 592f)
                close()
                moveTo(780f, 592f)
                lineTo(780f, 532f)
                lineTo(840f, 532f)
                lineTo(840f, 592f)
                lineTo(780f, 592f)
                close()
                moveTo(80f, 386f)
                lineTo(80f, 326f)
                lineTo(117f, 326f)
                quadTo(164f, 326f, 204f, 303.5f)
                quadTo(244f, 281f, 267f, 241f)
                quadTo(301f, 184f, 357.5f, 152f)
                quadTo(414f, 120f, 480f, 120f)
                quadTo(546f, 120f, 602.5f, 152f)
                quadTo(659f, 184f, 692f, 241f)
                quadTo(716f, 281f, 756f, 303.5f)
                quadTo(796f, 326f, 843f, 326f)
                lineTo(880f, 326f)
                lineTo(880f, 386f)
                lineTo(843f, 386f)
                quadTo(780f, 386f, 726.5f, 356f)
                quadTo(673f, 326f, 641f, 272f)
                quadTo(615f, 229f, 572.5f, 204.5f)
                quadTo(530f, 180f, 480f, 180f)
                quadTo(430f, 180f, 387.5f, 204.5f)
                quadTo(345f, 229f, 319f, 272f)
                quadTo(287f, 326f, 233.5f, 356f)
                quadTo(180f, 386f, 117f, 386f)
                lineTo(80f, 386f)
                close()
            }
        }.build()
        return _Cadence!!
    }

@Suppress("ObjectPropertyName")
private var _Cadence: ImageVector? = null
