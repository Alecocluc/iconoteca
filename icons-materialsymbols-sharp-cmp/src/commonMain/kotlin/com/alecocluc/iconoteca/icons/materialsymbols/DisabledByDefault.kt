package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DisabledByDefault: ImageVector
    get() {
        if (_DisabledByDefault != null) {
            return _DisabledByDefault!!
        }
        _DisabledByDefault = ImageVector.Builder(
            name = "DisabledByDefault",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(336f, 666f)
                lineTo(480f, 522f)
                lineTo(624f, 666f)
                lineTo(666f, 624f)
                lineTo(522f, 480f)
                lineTo(666f, 336f)
                lineTo(624f, 294f)
                lineTo(480f, 438f)
                lineTo(336f, 294f)
                lineTo(294f, 336f)
                lineTo(438f, 480f)
                lineTo(294f, 624f)
                lineTo(336f, 666f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _DisabledByDefault!!
    }

@Suppress("ObjectPropertyName")
private var _DisabledByDefault: ImageVector? = null
