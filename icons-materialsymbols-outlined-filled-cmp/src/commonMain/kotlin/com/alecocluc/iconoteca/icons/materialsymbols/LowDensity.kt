package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LowDensity: ImageVector
    get() {
        if (_LowDensity != null) {
            return _LowDensity!!
        }
        _LowDensity = ImageVector.Builder(
            name = "LowDensity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 438f)
                lineTo(180f, 438f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(439f, 180f)
                lineTo(439f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 345f)
                lineTo(120f, 285f)
                lineTo(180f, 285f)
                lineTo(180f, 345f)
                lineTo(120f, 345f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(285f, 510f)
                lineTo(285f, 450f)
                lineTo(345f, 450f)
                lineTo(345f, 510f)
                lineTo(285f, 510f)
                close()
                moveTo(285f, 180f)
                lineTo(285f, 120f)
                lineTo(345f, 120f)
                lineTo(345f, 180f)
                lineTo(285f, 180f)
                close()
                moveTo(450f, 510f)
                lineTo(450f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 510f)
                lineTo(450f, 510f)
                close()
                moveTo(450f, 345f)
                lineTo(450f, 285f)
                lineTo(510f, 285f)
                lineTo(510f, 345f)
                lineTo(450f, 345f)
                close()
            }
        }.build()
        return _LowDensity!!
    }

@Suppress("ObjectPropertyName")
private var _LowDensity: ImageVector? = null
