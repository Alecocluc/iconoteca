package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Hexagon: ImageVector
    get() {
        if (_Hexagon != null) {
            return _Hexagon!!
        }
        _Hexagon = ImageVector.Builder(
            name = "Hexagon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(307f, 840f)
                quadTo(291f, 840f, 277f, 832f)
                quadTo(263f, 824f, 255f, 810f)
                lineTo(81f, 510f)
                quadTo(73f, 496f, 73f, 480f)
                quadTo(73f, 464f, 81f, 450f)
                lineTo(255f, 150f)
                quadTo(263f, 136f, 277f, 128f)
                quadTo(291f, 120f, 307f, 120f)
                lineTo(653f, 120f)
                quadTo(669f, 120f, 683f, 128f)
                quadTo(697f, 136f, 705f, 150f)
                lineTo(879f, 450f)
                quadTo(887f, 464f, 887f, 480f)
                quadTo(887f, 496f, 879f, 510f)
                lineTo(705f, 810f)
                quadTo(697f, 824f, 683f, 832f)
                quadTo(669f, 840f, 653f, 840f)
                lineTo(307f, 840f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
