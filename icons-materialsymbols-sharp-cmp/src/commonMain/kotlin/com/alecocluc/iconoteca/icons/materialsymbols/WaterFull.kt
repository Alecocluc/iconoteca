package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WaterFull: ImageVector
    get() {
        if (_WaterFull != null) {
            return _WaterFull!!
        }
        _WaterFull = ImageVector.Builder(
            name = "WaterFull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(444f, 350f)
                quadTo(384f, 350f, 325f, 369.5f)
                quadTo(266f, 389f, 218f, 424f)
                lineTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(745f, 390f)
                lineTo(697f, 390f)
                quadTo(660f, 390f, 629f, 384.5f)
                quadTo(598f, 379f, 544f, 364f)
                quadTo(519f, 357f, 494.5f, 353.5f)
                quadTo(470f, 350f, 444f, 350f)
                close()
                moveTo(211f, 357f)
                quadTo(262f, 325f, 322.5f, 308f)
                quadTo(383f, 291f, 444f, 290f)
                quadTo(474f, 290f, 503.5f, 294f)
                quadTo(533f, 298f, 560f, 306f)
                quadTo(611f, 320f, 638f, 325f)
                quadTo(665f, 330f, 696f, 330f)
                lineTo(752f, 330f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(211f, 357f)
                close()
                moveTo(208f, 880f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(752f, 880f)
                lineTo(208f, 880f)
                close()
                moveTo(444f, 820f)
                lineTo(698f, 820f)
                lineTo(262f, 820f)
                lineTo(444f, 820f)
                close()
            }
        }.build()
        return _WaterFull!!
    }

@Suppress("ObjectPropertyName")
private var _WaterFull: ImageVector? = null
