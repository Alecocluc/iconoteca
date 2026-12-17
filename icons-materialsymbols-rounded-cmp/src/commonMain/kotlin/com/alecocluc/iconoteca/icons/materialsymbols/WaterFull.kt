package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WaterFull: ImageVector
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
                quadTo(660f, 390f, 629f, 384.7f)
                quadTo(598f, 379.41f, 544f, 364f)
                quadTo(519f, 357f, 494.5f, 353.5f)
                quadTo(470f, 350f, 444f, 350f)
                close()
                moveTo(211f, 357f)
                quadTo(262f, 325f, 322.5f, 308f)
                quadTo(383f, 291f, 444f, 290f)
                quadTo(474f, 290f, 503.5f, 294f)
                quadTo(533f, 298f, 560f, 306f)
                quadTo(611.13f, 320f, 638.23f, 325f)
                quadTo(665.32f, 330f, 696f, 330f)
                lineTo(752f, 330f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(211f, 357f)
                close()
                moveTo(262f, 880f)
                quadTo(239f, 880f, 221.66f, 865.07f)
                quadTo(204.31f, 850.14f, 202f, 827f)
                lineTo(128f, 154f)
                quadTo(125f, 124f, 145.11f, 102f)
                quadTo(165.21f, 80f, 195f, 80f)
                lineTo(765f, 80f)
                quadTo(794.79f, 80f, 814.89f, 102f)
                quadTo(835f, 124f, 832f, 154f)
                lineTo(758f, 827f)
                quadTo(755.69f, 850.14f, 738.34f, 865.07f)
                quadTo(721f, 880f, 698f, 880f)
                lineTo(262f, 880f)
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
