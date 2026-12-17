package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowLeft: ImageVector
    get() {
        if (_ArrowLeft != null) {
            return _ArrowLeft!!
        }
        _ArrowLeft = ImageVector.Builder(
            name = "ArrowLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(534f, 654f)
                lineTo(376f, 496f)
                quadTo(373f, 493f, 371f, 488.94f)
                quadTo(369f, 484.87f, 369f, 480f)
                quadTo(369f, 475.12f, 371f, 471.06f)
                quadTo(373f, 467f, 376f, 464f)
                lineTo(534f, 306f)
                quadTo(536f, 304f, 538.76f, 302.5f)
                quadTo(541.53f, 301f, 544.68f, 301f)
                quadTo(551f, 301f, 555.5f, 305.12f)
                quadTo(560f, 309.25f, 560f, 316f)
                lineTo(560f, 644f)
                quadTo(560f, 650.75f, 555.36f, 654.87f)
                quadTo(550.73f, 659f, 544.55f, 659f)
                quadTo(543f, 659f, 534f, 654f)
                close()
            }
        }.build()
        return _ArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft: ImageVector? = null
