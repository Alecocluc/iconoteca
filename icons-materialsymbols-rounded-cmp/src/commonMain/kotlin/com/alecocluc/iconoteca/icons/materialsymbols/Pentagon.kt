package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Pentagon: ImageVector
    get() {
        if (_Pentagon != null) {
            return _Pentagon!!
        }
        _Pentagon = ImageVector.Builder(
            name = "Pentagon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(283.6f, 780f)
                lineTo(676f, 780f)
                lineTo(809f, 383f)
                lineTo(480f, 154f)
                lineTo(151f, 383f)
                lineTo(283.6f, 780f)
                close()
                moveTo(283f, 840f)
                quadTo(263.5f, 840f, 247.75f, 828.82f)
                quadTo(232f, 817.64f, 226f, 799f)
                lineTo(94f, 402f)
                quadTo(88f, 383f, 94.11f, 364.15f)
                quadTo(100.21f, 345.31f, 117f, 334f)
                lineTo(446f, 104f)
                quadTo(462f, 93f, 480f, 93f)
                quadTo(498f, 93f, 514f, 104f)
                lineTo(843f, 334f)
                quadTo(859.79f, 345.31f, 865.89f, 364.15f)
                quadTo(872f, 383f, 866f, 402f)
                lineTo(734f, 799f)
                quadTo(728f, 817.64f, 712.25f, 828.82f)
                quadTo(696.5f, 840f, 677f, 840f)
                lineTo(283f, 840f)
                close()
                moveTo(480f, 467f)
                close()
            }
        }.build()
        return _Pentagon!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon: ImageVector? = null
