package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DirectionsAlt: ImageVector
    get() {
        if (_DirectionsAlt != null) {
            return _DirectionsAlt!!
        }
        _DirectionsAlt = ImageVector.Builder(
            name = "DirectionsAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(480f, 677f)
                lineTo(677f, 480f)
                lineTo(480f, 283f)
                lineTo(437f, 326f)
                lineTo(561f, 450f)
                lineTo(283f, 450f)
                lineTo(283f, 510f)
                lineTo(561f, 510f)
                lineTo(437f, 634f)
                lineTo(480f, 677f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _DirectionsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsAlt: ImageVector? = null
