package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Fullscreen: ImageVector
    get() {
        if (_Fullscreen != null) {
            return _Fullscreen!!
        }
        _Fullscreen = ImageVector.Builder(
            name = "Fullscreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 647f)
                lineTo(180f, 647f)
                lineTo(180f, 780f)
                lineTo(313f, 780f)
                lineTo(313f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(647f, 840f)
                lineTo(647f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 647f)
                lineTo(840f, 647f)
                lineTo(840f, 840f)
                lineTo(647f, 840f)
                close()
                moveTo(120f, 313f)
                lineTo(120f, 120f)
                lineTo(313f, 120f)
                lineTo(313f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 313f)
                lineTo(120f, 313f)
                close()
                moveTo(780f, 313f)
                lineTo(780f, 180f)
                lineTo(647f, 180f)
                lineTo(647f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 313f)
                lineTo(780f, 313f)
                close()
            }
        }.build()
        return _Fullscreen!!
    }

@Suppress("ObjectPropertyName")
private var _Fullscreen: ImageVector? = null
