package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowForwardIos: ImageVector
    get() {
        if (_ArrowForwardIos != null) {
            return _ArrowForwardIos!!
        }
        _ArrowForwardIos = ImageVector.Builder(
            name = "ArrowForwardIos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(591f, 478f)
                lineTo(276f, 163f)
                quadTo(265f, 152f, 265f, 135.5f)
                quadTo(265f, 119f, 276f, 107f)
                quadTo(288f, 95f, 304.5f, 95f)
                quadTo(321f, 95f, 333f, 107f)
                lineTo(662f, 436f)
                quadTo(671f, 445f, 675f, 456f)
                quadTo(679f, 467f, 679f, 478f)
                quadTo(679f, 489f, 675f, 500f)
                quadTo(671f, 511f, 662f, 520f)
                lineTo(332f, 850f)
                quadTo(320f, 862f, 304f, 861.5f)
                quadTo(288f, 861f, 276f, 849f)
                quadTo(265f, 837f, 264.5f, 821f)
                quadTo(264f, 805f, 276f, 793f)
                lineTo(591f, 478f)
                close()
            }
        }.build()
        return _ArrowForwardIos!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardIos: ImageVector? = null
