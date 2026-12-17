package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Directions: ImageVector
    get() {
        if (_Directions != null) {
            return _Directions!!
        }
        _Directions = ImageVector.Builder(
            name = "Directions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 600f)
                lineTo(380f, 600f)
                lineTo(380f, 470f)
                lineTo(564f, 470f)
                lineTo(564f, 555f)
                lineTo(680f, 440f)
                lineTo(564f, 324f)
                lineTo(564f, 410f)
                lineTo(320f, 410f)
                lineTo(320f, 600f)
                close()
                moveTo(480f, 910f)
                lineTo(50f, 480f)
                lineTo(480f, 50f)
                lineTo(910f, 480f)
                lineTo(480f, 910f)
                close()
                moveTo(480f, 824f)
                lineTo(824f, 480f)
                lineTo(480f, 136f)
                lineTo(136f, 480f)
                lineTo(480f, 824f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Directions!!
    }

@Suppress("ObjectPropertyName")
private var _Directions: ImageVector? = null
