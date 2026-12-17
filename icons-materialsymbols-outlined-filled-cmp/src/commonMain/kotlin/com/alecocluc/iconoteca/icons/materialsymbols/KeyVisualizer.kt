package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyVisualizer: ImageVector
    get() {
        if (_KeyVisualizer != null) {
            return _KeyVisualizer!!
        }
        _KeyVisualizer = ImageVector.Builder(
            name = "KeyVisualizer",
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
                lineTo(240f, 780f)
                lineTo(240f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 615f)
                lineTo(442f, 615f)
                lineTo(442f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(120f, 345f)
                lineTo(120f, 285f)
                lineTo(442f, 285f)
                lineTo(442f, 345f)
                lineTo(120f, 345f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(240f, 120f)
                lineTo(240f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(322f, 840f)
                lineTo(322f, 780f)
                lineTo(442f, 780f)
                lineTo(442f, 840f)
                lineTo(322f, 840f)
                close()
                moveTo(320f, 180f)
                lineTo(320f, 120f)
                lineTo(440f, 120f)
                lineTo(440f, 180f)
                lineTo(320f, 180f)
                close()
                moveTo(523f, 840f)
                lineTo(523f, 780f)
                lineTo(638f, 780f)
                lineTo(638f, 840f)
                lineTo(523f, 840f)
                close()
                moveTo(520f, 675f)
                lineTo(520f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(520f, 675f)
                close()
                moveTo(520f, 345f)
                lineTo(520f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 345f)
                lineTo(520f, 345f)
                close()
                moveTo(520f, 180f)
                lineTo(520f, 120f)
                lineTo(640f, 120f)
                lineTo(640f, 180f)
                lineTo(520f, 180f)
                close()
                moveTo(720f, 840f)
                lineTo(720f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(720f, 840f)
                close()
                moveTo(720f, 180f)
                lineTo(720f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(720f, 180f)
                close()
            }
        }.build()
        return _KeyVisualizer!!
    }

@Suppress("ObjectPropertyName")
private var _KeyVisualizer: ImageVector? = null
