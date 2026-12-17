package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Hexagon: ImageVector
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
                quadTo(291f, 840f, 277.21f, 832.12f)
                quadTo(263.43f, 824.25f, 255f, 810f)
                lineTo(81f, 510f)
                quadTo(73f, 495.67f, 73f, 479.84f)
                quadTo(73f, 464f, 81f, 450f)
                lineTo(255f, 150f)
                quadTo(263.43f, 135.75f, 277.21f, 127.87f)
                quadTo(291f, 120f, 307f, 120f)
                lineTo(653f, 120f)
                quadTo(669f, 120f, 682.79f, 127.87f)
                quadTo(696.57f, 135.75f, 705f, 150f)
                lineTo(879f, 450f)
                quadTo(887f, 464.33f, 887f, 480.16f)
                quadTo(887f, 496f, 879f, 510f)
                lineTo(705f, 810f)
                quadTo(696.57f, 824.25f, 682.79f, 832.12f)
                quadTo(669f, 840f, 653f, 840f)
                lineTo(307f, 840f)
                close()
                moveTo(306f, 780f)
                lineTo(654f, 780f)
                lineTo(826f, 480f)
                lineTo(654f, 180f)
                lineTo(306f, 180f)
                lineTo(133f, 480f)
                lineTo(306f, 780f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
