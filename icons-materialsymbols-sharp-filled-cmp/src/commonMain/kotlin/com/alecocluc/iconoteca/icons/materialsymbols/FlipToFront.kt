package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FlipToFront: ImageVector
    get() {
        if (_FlipToFront != null) {
            return _FlipToFront!!
        }
        _FlipToFront = ImageVector.Builder(
            name = "FlipToFront",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 675f)
                lineTo(285f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 675f)
                lineTo(285f, 675f)
                close()
                moveTo(345f, 615f)
                lineTo(780f, 615f)
                lineTo(780f, 180f)
                lineTo(345f, 180f)
                lineTo(345f, 615f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(180f, 780f)
                lineTo(180f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 615f)
                lineTo(180f, 615f)
                lineTo(180f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(180f, 450f)
                lineTo(180f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(120f, 345f)
                lineTo(120f, 285f)
                lineTo(180f, 285f)
                lineTo(180f, 345f)
                lineTo(120f, 345f)
                close()
                moveTo(285f, 840f)
                lineTo(285f, 780f)
                lineTo(345f, 780f)
                lineTo(345f, 840f)
                lineTo(285f, 840f)
                close()
                moveTo(450f, 840f)
                lineTo(450f, 780f)
                lineTo(510f, 780f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(615f, 840f)
                lineTo(615f, 780f)
                lineTo(675f, 780f)
                lineTo(675f, 840f)
                lineTo(615f, 840f)
                close()
            }
        }.build()
        return _FlipToFront!!
    }

@Suppress("ObjectPropertyName")
private var _FlipToFront: ImageVector? = null
