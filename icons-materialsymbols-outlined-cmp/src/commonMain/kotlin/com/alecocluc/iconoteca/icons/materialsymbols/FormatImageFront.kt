package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatImageFront: ImageVector
    get() {
        if (_FormatImageFront != null) {
            return _FormatImageFront!!
        }
        _FormatImageFront = ImageVector.Builder(
            name = "FormatImageFront",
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
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 615f)
                lineTo(205f, 615f)
                lineTo(205f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(285f, 675f)
                lineTo(285f, 285f)
                lineTo(675f, 285f)
                lineTo(675f, 675f)
                lineTo(285f, 675f)
                close()
                moveTo(755f, 675f)
                lineTo(755f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(755f, 675f)
                close()
                moveTo(345f, 615f)
                lineTo(615f, 615f)
                lineTo(615f, 345f)
                lineTo(345f, 345f)
                lineTo(345f, 615f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(205f, 450f)
                lineTo(205f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(755f, 510f)
                lineTo(755f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(755f, 510f)
                close()
                moveTo(120f, 345f)
                lineTo(120f, 285f)
                lineTo(205f, 285f)
                lineTo(205f, 345f)
                lineTo(120f, 345f)
                close()
                moveTo(755f, 345f)
                lineTo(755f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 345f)
                lineTo(755f, 345f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _FormatImageFront!!
    }

@Suppress("ObjectPropertyName")
private var _FormatImageFront: ImageVector? = null
