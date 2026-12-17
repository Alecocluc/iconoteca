package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Nightlight: ImageVector
    get() {
        if (_Nightlight != null) {
            return _Nightlight!!
        }
        _Nightlight = ImageVector.Builder(
            name = "Nightlight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 880f)
                quadTo(478f, 880f, 405f, 848.5f)
                quadTo(332f, 817f, 277.5f, 762.5f)
                quadTo(223f, 708f, 191.5f, 635f)
                quadTo(160f, 562f, 160f, 479.5f)
                quadTo(160f, 397f, 191.5f, 324.5f)
                quadTo(223f, 252f, 277.5f, 197.5f)
                quadTo(332f, 143f, 405f, 111.5f)
                quadTo(478f, 80f, 560f, 80f)
                quadTo(614f, 80f, 665f, 94f)
                quadTo(716f, 108f, 760f, 134f)
                quadTo(669f, 187f, 614.5f, 277.5f)
                quadTo(560f, 368f, 560f, 480f)
                quadTo(560f, 592f, 614.5f, 682.5f)
                quadTo(669f, 773f, 760f, 826f)
                quadTo(716f, 852f, 665f, 866f)
                quadTo(614f, 880f, 560f, 880f)
                close()
            }
        }.build()
        return _Nightlight!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlight: ImageVector? = null
