package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BorderOuter: ImageVector
    get() {
        if (_BorderOuter != null) {
            return _BorderOuter!!
        }
        _BorderOuter = ImageVector.Builder(
            name = "BorderOuter",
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
                moveTo(285f, 510f)
                lineTo(285f, 450f)
                lineTo(345f, 450f)
                lineTo(345f, 510f)
                lineTo(285f, 510f)
                close()
                moveTo(450f, 675f)
                lineTo(450f, 615f)
                lineTo(510f, 615f)
                lineTo(510f, 675f)
                lineTo(450f, 675f)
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
                moveTo(615f, 510f)
                lineTo(615f, 450f)
                lineTo(675f, 450f)
                lineTo(675f, 510f)
                lineTo(615f, 510f)
                close()
            }
        }.build()
        return _BorderOuter!!
    }

@Suppress("ObjectPropertyName")
private var _BorderOuter: ImageVector? = null
