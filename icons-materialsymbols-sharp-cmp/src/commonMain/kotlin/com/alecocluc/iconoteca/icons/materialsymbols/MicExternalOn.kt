package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MicExternalOn: ImageVector
    get() {
        if (_MicExternalOn != null) {
            return _MicExternalOn!!
        }
        _MicExternalOn = ImageVector.Builder(
            name = "MicExternalOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 268f)
                quadTo(170f, 253f, 165f, 234f)
                quadTo(160f, 215f, 160f, 195f)
                quadTo(160f, 147f, 193f, 113.5f)
                quadTo(226f, 80f, 274f, 80f)
                quadTo(322f, 80f, 355f, 113.5f)
                quadTo(388f, 147f, 388f, 195f)
                quadTo(388f, 215f, 383f, 234f)
                quadTo(378f, 253f, 364f, 268f)
                lineTo(184f, 268f)
                close()
                moveTo(241f, 880f)
                lineTo(241f, 725f)
                lineTo(207f, 725f)
                lineTo(167f, 309f)
                lineTo(381f, 309f)
                lineTo(341f, 725f)
                lineTo(301f, 725f)
                lineTo(301f, 820f)
                lineTo(490f, 820f)
                lineTo(490f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(740f, 880f)
                lineTo(740f, 140f)
                lineTo(550f, 140f)
                lineTo(550f, 880f)
                lineTo(241f, 880f)
                close()
                moveTo(261f, 665f)
                lineTo(287f, 665f)
                lineTo(315f, 369f)
                lineTo(233f, 369f)
                lineTo(261f, 665f)
                close()
                moveTo(287f, 369f)
                lineTo(233f, 369f)
                lineTo(315f, 369f)
                lineTo(287f, 369f)
                close()
            }
        }.build()
        return _MicExternalOn!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOn: ImageVector? = null
