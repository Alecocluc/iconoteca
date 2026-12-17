package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowRight: ImageVector
    get() {
        if (_ArrowRight != null) {
            return _ArrowRight!!
        }
        _ArrowRight = ImageVector.Builder(
            name = "ArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(415.32f, 659f)
                quadTo(409f, 659f, 404.5f, 654.87f)
                quadTo(400f, 650.75f, 400f, 644f)
                lineTo(400f, 316f)
                quadTo(400f, 309.25f, 404.64f, 305.12f)
                quadTo(409.27f, 301f, 415.45f, 301f)
                quadTo(417f, 301f, 426f, 306f)
                lineTo(584f, 464f)
                quadTo(587f, 467f, 589f, 471.06f)
                quadTo(591f, 475.12f, 591f, 480f)
                quadTo(591f, 484.87f, 589f, 488.94f)
                quadTo(587f, 493f, 584f, 496f)
                lineTo(426f, 654f)
                quadTo(424f, 656f, 421.24f, 657.5f)
                quadTo(418.47f, 659f, 415.32f, 659f)
                close()
            }
        }.build()
        return _ArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRight: ImageVector? = null
