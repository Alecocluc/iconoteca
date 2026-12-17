package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Category: ImageVector
    get() {
        if (_Category != null) {
            return _Category!!
        }
        _Category = ImageVector.Builder(
            name = "Category",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 434f)
                lineTo(481f, 80f)
                lineTo(701f, 434f)
                lineTo(261f, 434f)
                close()
                moveTo(705.65f, 880f)
                quadTo(633f, 880f, 582.5f, 829.35f)
                quadTo(532f, 778.71f, 532f, 706.35f)
                quadTo(532f, 634f, 582.65f, 583f)
                quadTo(633.29f, 532f, 705.65f, 532f)
                quadTo(778f, 532f, 829f, 582.85f)
                quadTo(880f, 633.71f, 880f, 706.35f)
                quadTo(880f, 779f, 829.15f, 829.5f)
                quadTo(778.29f, 880f, 705.65f, 880f)
                close()
                moveTo(120f, 855f)
                lineTo(120f, 551f)
                lineTo(424f, 551f)
                lineTo(424f, 855f)
                lineTo(120f, 855f)
                close()
            }
        }.build()
        return _Category!!
    }

@Suppress("ObjectPropertyName")
private var _Category: ImageVector? = null
