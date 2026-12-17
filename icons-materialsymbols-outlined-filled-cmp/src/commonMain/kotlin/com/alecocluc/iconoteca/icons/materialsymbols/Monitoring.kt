package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Monitoring: ImageVector
    get() {
        if (_Monitoring != null) {
            return _Monitoring!!
        }
        _Monitoring = ImageVector.Builder(
            name = "Monitoring",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 764f)
                lineTo(180f, 704f)
                lineTo(180f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(285f, 840f)
                lineTo(285f, 604f)
                lineTo(345f, 544f)
                lineTo(345f, 840f)
                lineTo(285f, 840f)
                close()
                moveTo(450f, 840f)
                lineTo(450f, 544f)
                lineTo(510f, 605f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(615f, 840f)
                lineTo(615f, 605f)
                lineTo(675f, 545f)
                lineTo(675f, 840f)
                lineTo(615f, 840f)
                close()
                moveTo(780f, 840f)
                lineTo(780f, 444f)
                lineTo(840f, 384f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
                moveTo(120f, 604f)
                lineTo(120f, 519f)
                lineTo(400f, 241f)
                lineTo(560f, 401f)
                lineTo(840f, 120f)
                lineTo(840f, 205f)
                lineTo(560f, 486f)
                lineTo(400f, 326f)
                lineTo(120f, 604f)
                close()
            }
        }.build()
        return _Monitoring!!
    }

@Suppress("ObjectPropertyName")
private var _Monitoring: ImageVector? = null
