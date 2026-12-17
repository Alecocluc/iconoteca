package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FitWidth: ImageVector
    get() {
        if (_FitWidth != null) {
            return _FitWidth!!
        }
        _FitWidth = ImageVector.Builder(
            name = "FitWidth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(780f, 840f)
                lineTo(780f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
                moveTo(285f, 510f)
                lineTo(285f, 450f)
                lineTo(345f, 450f)
                lineTo(345f, 510f)
                lineTo(285f, 510f)
                close()
                moveTo(450f, 510f)
                lineTo(450f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 510f)
                lineTo(450f, 510f)
                close()
                moveTo(615f, 510f)
                lineTo(615f, 450f)
                lineTo(675f, 450f)
                lineTo(675f, 510f)
                lineTo(615f, 510f)
                close()
            }
        }.build()
        return _FitWidth!!
    }

@Suppress("ObjectPropertyName")
private var _FitWidth: ImageVector? = null
