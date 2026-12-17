package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowMenuClose: ImageVector
    get() {
        if (_ArrowMenuClose != null) {
            return _ArrowMenuClose!!
        }
        _ArrowMenuClose = ImageVector.Builder(
            name = "ArrowMenuClose",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 634f)
                lineTo(262f, 502f)
                quadTo(253f, 493f, 253f, 480f)
                quadTo(253f, 467f, 262f, 458f)
                lineTo(400f, 326f)
                quadTo(408f, 319f, 416.5f, 322.5f)
                quadTo(425f, 326f, 425f, 336f)
                lineTo(425f, 624f)
                quadTo(425f, 634f, 416.5f, 637.5f)
                quadTo(408f, 641f, 400f, 634f)
                close()
                moveTo(540f, 810f)
                lineTo(540f, 150f)
                quadTo(540f, 137f, 548.5f, 128.5f)
                quadTo(557f, 120f, 570f, 120f)
                quadTo(583f, 120f, 591.5f, 128.5f)
                quadTo(600f, 137f, 600f, 150f)
                lineTo(600f, 810f)
                quadTo(600f, 823f, 591.5f, 831.5f)
                quadTo(583f, 840f, 570f, 840f)
                quadTo(557f, 840f, 548.5f, 831.5f)
                quadTo(540f, 823f, 540f, 810f)
                close()
            }
        }.build()
        return _ArrowMenuClose!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMenuClose: ImageVector? = null
