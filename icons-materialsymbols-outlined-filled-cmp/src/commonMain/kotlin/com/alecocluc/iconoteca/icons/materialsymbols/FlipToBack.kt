package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlipToBack: ImageVector
    get() {
        if (_FlipToBack != null) {
            return _FlipToBack!!
        }
        _FlipToBack = ImageVector.Builder(
            name = "FlipToBack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 285f)
                lineTo(180f, 285f)
                lineTo(180f, 780f)
                lineTo(675f, 780f)
                lineTo(675f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(345f, 615f)
                lineTo(345f, 675f)
                quadTo(320.25f, 675f, 302.63f, 657.37f)
                quadTo(285f, 639.75f, 285f, 615f)
                lineTo(345f, 615f)
                close()
                moveTo(285f, 510f)
                lineTo(285f, 450f)
                lineTo(345f, 450f)
                lineTo(345f, 510f)
                lineTo(285f, 510f)
                close()
                moveTo(285f, 345f)
                lineTo(285f, 285f)
                lineTo(345f, 285f)
                lineTo(345f, 345f)
                lineTo(285f, 345f)
                close()
                moveTo(345f, 180f)
                lineTo(285f, 180f)
                quadTo(285f, 155.25f, 302.63f, 137.62f)
                quadTo(320.25f, 120f, 345f, 120f)
                lineTo(345f, 180f)
                close()
                moveTo(450f, 675f)
                lineTo(450f, 615f)
                lineTo(510f, 615f)
                lineTo(510f, 675f)
                lineTo(450f, 675f)
                close()
                moveTo(450f, 180f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 180f)
                lineTo(450f, 180f)
                close()
                moveTo(615f, 180f)
                lineTo(615f, 120f)
                lineTo(675f, 120f)
                lineTo(675f, 180f)
                lineTo(615f, 180f)
                close()
                moveTo(615f, 675f)
                lineTo(615f, 615f)
                lineTo(675f, 615f)
                lineTo(675f, 675f)
                lineTo(615f, 675f)
                close()
                moveTo(780f, 180f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(780f, 180f)
                close()
                moveTo(780f, 615f)
                lineTo(840f, 615f)
                quadTo(840f, 639.75f, 822.38f, 657.37f)
                quadTo(804.75f, 675f, 780f, 675f)
                lineTo(780f, 615f)
                close()
                moveTo(780f, 510f)
                lineTo(780f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(780f, 510f)
                close()
                moveTo(780f, 345f)
                lineTo(780f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 345f)
                lineTo(780f, 345f)
                close()
            }
        }.build()
        return _FlipToBack!!
    }

@Suppress("ObjectPropertyName")
private var _FlipToBack: ImageVector? = null
