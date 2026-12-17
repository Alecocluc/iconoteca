package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineEnd: ImageVector
    get() {
        if (_LineEnd != null) {
            return _LineEnd!!
        }
        _LineEnd = ImageVector.Builder(
            name = "LineEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(790f, 570f)
                quadTo(760.91f, 570f, 737.46f, 553f)
                quadTo(714f, 536f, 705f, 510f)
                lineTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(705f, 450f)
                quadTo(714f, 424f, 737.46f, 407f)
                quadTo(760.91f, 390f, 790f, 390f)
                quadTo(827.8f, 390f, 853.9f, 416.14f)
                quadTo(880f, 442.28f, 880f, 480.14f)
                quadTo(880f, 518f, 853.9f, 544f)
                quadTo(827.8f, 570f, 790f, 570f)
                close()
            }
        }.build()
        return _LineEnd!!
    }

@Suppress("ObjectPropertyName")
private var _LineEnd: ImageVector? = null
