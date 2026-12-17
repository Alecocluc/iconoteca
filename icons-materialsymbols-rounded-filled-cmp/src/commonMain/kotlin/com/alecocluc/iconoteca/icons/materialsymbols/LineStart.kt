package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineStart: ImageVector
    get() {
        if (_LineStart != null) {
            return _LineStart!!
        }
        _LineStart = ImageVector.Builder(
            name = "LineStart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170f, 570f)
                quadTo(132.2f, 570f, 106.1f, 543.86f)
                quadTo(80f, 517.72f, 80f, 479.86f)
                quadTo(80f, 442f, 106.1f, 416f)
                quadTo(132.2f, 390f, 170f, 390f)
                quadTo(199.09f, 390f, 222.54f, 407f)
                quadTo(246f, 424f, 255f, 450f)
                lineTo(850f, 450f)
                quadTo(862.75f, 450f, 871.38f, 458.68f)
                quadTo(880f, 467.35f, 880f, 480.18f)
                quadTo(880f, 493f, 871.38f, 501.5f)
                quadTo(862.75f, 510f, 850f, 510f)
                lineTo(255f, 510f)
                quadTo(246f, 536f, 222.54f, 553f)
                quadTo(199.09f, 570f, 170f, 570f)
                close()
            }
        }.build()
        return _LineStart!!
    }

@Suppress("ObjectPropertyName")
private var _LineStart: ImageVector? = null
