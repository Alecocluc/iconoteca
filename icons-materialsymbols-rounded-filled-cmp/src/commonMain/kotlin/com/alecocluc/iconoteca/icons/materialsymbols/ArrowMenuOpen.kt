package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowMenuOpen: ImageVector
    get() {
        if (_ArrowMenuOpen != null) {
            return _ArrowMenuOpen!!
        }
        _ArrowMenuOpen = ImageVector.Builder(
            name = "ArrowMenuOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 810f)
                lineTo(360f, 150f)
                quadTo(360f, 137f, 368.5f, 128.5f)
                quadTo(377f, 120f, 390f, 120f)
                quadTo(403f, 120f, 411.5f, 128.5f)
                quadTo(420f, 137f, 420f, 150f)
                lineTo(420f, 810f)
                quadTo(420f, 823f, 411.5f, 831.5f)
                quadTo(403f, 840f, 390f, 840f)
                quadTo(377f, 840f, 368.5f, 831.5f)
                quadTo(360f, 823f, 360f, 810f)
                close()
                moveTo(535f, 624f)
                lineTo(535f, 336f)
                quadTo(535f, 326f, 543.5f, 322.5f)
                quadTo(552f, 319f, 560f, 326f)
                lineTo(698f, 458f)
                quadTo(707f, 467f, 707f, 480f)
                quadTo(707f, 493f, 698f, 502f)
                lineTo(560f, 634f)
                quadTo(552f, 641f, 543.5f, 637.5f)
                quadTo(535f, 634f, 535f, 624f)
                close()
            }
        }.build()
        return _ArrowMenuOpen!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMenuOpen: ImageVector? = null
