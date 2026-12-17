package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlipToFront: ImageVector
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
                moveTo(345f, 675f)
                quadTo(321f, 675f, 303f, 657f)
                quadTo(285f, 639f, 285f, 615f)
                lineTo(285f, 180f)
                quadTo(285f, 156f, 303f, 138f)
                quadTo(321f, 120f, 345f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 615f)
                quadTo(840f, 639f, 822f, 657f)
                quadTo(804f, 675f, 780f, 675f)
                lineTo(345f, 675f)
                close()
                moveTo(345f, 615f)
                lineTo(780f, 615f)
                lineTo(780f, 180f)
                lineTo(345f, 180f)
                lineTo(345f, 615f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(180f, 780f)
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
