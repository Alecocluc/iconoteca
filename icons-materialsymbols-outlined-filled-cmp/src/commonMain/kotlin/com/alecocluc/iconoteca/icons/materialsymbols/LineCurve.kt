package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LineCurve: ImageVector
    get() {
        if (_LineCurve != null) {
            return _LineCurve!!
        }
        _LineCurve = ImageVector.Builder(
            name = "LineCurve",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 800f)
                quadTo(730f, 681.83f, 685f, 577.91f)
                quadTo(640f, 474f, 563f, 397f)
                quadTo(486f, 320f, 382.09f, 275f)
                quadTo(278.17f, 230f, 160f, 230f)
                lineTo(160f, 170f)
                quadTo(291f, 170f, 405.44f, 219.61f)
                quadTo(519.87f, 269.21f, 605.33f, 354.67f)
                quadTo(690.79f, 440.13f, 740.39f, 554.56f)
                quadTo(790f, 669f, 790f, 800f)
                lineTo(730f, 800f)
                close()
            }
        }.build()
        return _LineCurve!!
    }

@Suppress("ObjectPropertyName")
private var _LineCurve: ImageVector? = null
