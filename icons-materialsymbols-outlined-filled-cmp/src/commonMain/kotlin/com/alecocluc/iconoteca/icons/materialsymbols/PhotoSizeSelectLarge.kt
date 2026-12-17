package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PhotoSizeSelectLarge: ImageVector
    get() {
        if (_PhotoSizeSelectLarge != null) {
            return _PhotoSizeSelectLarge!!
        }
        _PhotoSizeSelectLarge = ImageVector.Builder(
            name = "PhotoSizeSelectLarge",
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
                lineTo(675f, 285f)
                lineTo(675f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(215f, 737f)
                lineTo(598f, 737f)
                lineTo(467f, 564f)
                lineTo(367.33f, 701f)
                lineTo(306f, 615f)
                lineTo(215f, 737f)
                close()
                moveTo(180f, 180f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(180f, 180f)
                close()
                moveTo(285f, 180f)
                lineTo(285f, 120f)
                lineTo(345f, 120f)
                lineTo(345f, 180f)
                lineTo(285f, 180f)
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
                moveTo(780f, 180f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(780f, 180f)
                close()
                moveTo(780f, 780f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(780f, 780f)
                close()
                moveTo(780f, 675f)
                lineTo(780f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(780f, 675f)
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
        return _PhotoSizeSelectLarge!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoSizeSelectLarge: ImageVector? = null
