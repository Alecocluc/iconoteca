package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Apartment: ImageVector
    get() {
        if (_Apartment != null) {
            return _Apartment!!
        }
        _Apartment = ImageVector.Builder(
            name = "Apartment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 285f)
                lineTo(285f, 285f)
                lineTo(285f, 120f)
                lineTo(675f, 120f)
                lineTo(675f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 840f)
                lineTo(533f, 840f)
                lineTo(533f, 675f)
                lineTo(427f, 675f)
                lineTo(427f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(285f, 780f)
                lineTo(285f, 675f)
                lineTo(180f, 675f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 615f)
                lineTo(285f, 615f)
                lineTo(285f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 615f)
                close()
                moveTo(180f, 450f)
                lineTo(285f, 450f)
                lineTo(285f, 345f)
                lineTo(180f, 345f)
                lineTo(180f, 450f)
                close()
                moveTo(345f, 615f)
                lineTo(450f, 615f)
                lineTo(450f, 510f)
                lineTo(345f, 510f)
                lineTo(345f, 615f)
                close()
                moveTo(345f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 345f)
                lineTo(345f, 345f)
                lineTo(345f, 450f)
                close()
                moveTo(345f, 285f)
                lineTo(450f, 285f)
                lineTo(450f, 180f)
                lineTo(345f, 180f)
                lineTo(345f, 285f)
                close()
                moveTo(510f, 615f)
                lineTo(615f, 615f)
                lineTo(615f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 615f)
                close()
                moveTo(510f, 450f)
                lineTo(615f, 450f)
                lineTo(615f, 345f)
                lineTo(510f, 345f)
                lineTo(510f, 450f)
                close()
                moveTo(510f, 285f)
                lineTo(615f, 285f)
                lineTo(615f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 285f)
                close()
                moveTo(675f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 675f)
                lineTo(675f, 675f)
                lineTo(675f, 780f)
                close()
                moveTo(675f, 615f)
                lineTo(780f, 615f)
                lineTo(780f, 510f)
                lineTo(675f, 510f)
                lineTo(675f, 615f)
                close()
            }
        }.build()
        return _Apartment!!
    }

@Suppress("ObjectPropertyName")
private var _Apartment: ImageVector? = null
