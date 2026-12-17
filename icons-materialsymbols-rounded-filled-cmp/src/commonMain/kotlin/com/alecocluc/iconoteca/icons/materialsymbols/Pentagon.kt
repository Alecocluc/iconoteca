package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Pentagon: ImageVector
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
                moveTo(283f, 840f)
                quadTo(263f, 840f, 247.5f, 829f)
                quadTo(232f, 818f, 226f, 799f)
                lineTo(94f, 402f)
                quadTo(88f, 383f, 94f, 364f)
                quadTo(100f, 345f, 117f, 334f)
                lineTo(446f, 104f)
                quadTo(462f, 93f, 480f, 93f)
                quadTo(498f, 93f, 514f, 104f)
                lineTo(843f, 334f)
                quadTo(860f, 345f, 866f, 364f)
                quadTo(872f, 383f, 866f, 402f)
                lineTo(734f, 799f)
                quadTo(728f, 818f, 712.5f, 829f)
                quadTo(697f, 840f, 677f, 840f)
                lineTo(283f, 840f)
                close()
            }
        }.build()
        return _Pentagon!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon: ImageVector? = null
