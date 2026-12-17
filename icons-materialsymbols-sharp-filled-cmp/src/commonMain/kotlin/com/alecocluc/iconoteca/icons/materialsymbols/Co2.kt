package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Co2: ImageVector
    get() {
        if (_Co2 != null) {
            return _Co2!!
        }
        _Co2 = ImageVector.Builder(
            name = "Co2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(406f, 594f)
                lineTo(406f, 366f)
                lineTo(594f, 366f)
                lineTo(594f, 594f)
                lineTo(406f, 594f)
                close()
                moveTo(454f, 546f)
                lineTo(546f, 546f)
                lineTo(546f, 414f)
                lineTo(454f, 414f)
                lineTo(454f, 546f)
                close()
                moveTo(126f, 594f)
                lineTo(126f, 366f)
                lineTo(314f, 366f)
                lineTo(314f, 434f)
                lineTo(266f, 434f)
                lineTo(266f, 414f)
                lineTo(174f, 414f)
                lineTo(174f, 546f)
                lineTo(266f, 546f)
                lineTo(266f, 526f)
                lineTo(314f, 526f)
                lineTo(314f, 594f)
                lineTo(126f, 594f)
                close()
                moveTo(686f, 714f)
                lineTo(686f, 586f)
                lineTo(806f, 586f)
                lineTo(806f, 534f)
                lineTo(686f, 534f)
                lineTo(686f, 486f)
                lineTo(854f, 486f)
                lineTo(854f, 614f)
                lineTo(734f, 614f)
                lineTo(734f, 666f)
                lineTo(854f, 666f)
                lineTo(854f, 714f)
                lineTo(686f, 714f)
                close()
            }
        }.build()
        return _Co2!!
    }

@Suppress("ObjectPropertyName")
private var _Co2: ImageVector? = null
