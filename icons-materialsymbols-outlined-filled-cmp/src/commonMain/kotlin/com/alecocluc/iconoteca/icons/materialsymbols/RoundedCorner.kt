package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RoundedCorner: ImageVector
    get() {
        if (_RoundedCorner != null) {
            return _RoundedCorner!!
        }
        _RoundedCorner = ImageVector.Builder(
            name = "RoundedCorner",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(285f, 840f)
                lineTo(285f, 780f)
                lineTo(345f, 780f)
                lineTo(345f, 840f)
                lineTo(285f, 840f)
                close()
                moveTo(285f, 180f)
                lineTo(285f, 120f)
                lineTo(345f, 120f)
                lineTo(345f, 180f)
                lineTo(285f, 180f)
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
                moveTo(780f, 840f)
                lineTo(780f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
                moveTo(780f, 675f)
                lineTo(780f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(780f, 675f)
                close()
                moveTo(840f, 510f)
                lineTo(780f, 510f)
                lineTo(780f, 315f)
                quadTo(780f, 258f, 741f, 219f)
                quadTo(702f, 180f, 645f, 180f)
                lineTo(450f, 180f)
                lineTo(450f, 120f)
                lineTo(645f, 120f)
                quadTo(725.93f, 120f, 782.96f, 177.04f)
                quadTo(840f, 234.07f, 840f, 315f)
                lineTo(840f, 510f)
                close()
            }
        }.build()
        return _RoundedCorner!!
    }

@Suppress("ObjectPropertyName")
private var _RoundedCorner: ImageVector? = null
