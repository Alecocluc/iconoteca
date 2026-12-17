package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowMenuClose: ImageVector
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
                moveTo(425f, 659f)
                lineTo(425f, 301f)
                lineTo(240f, 480f)
                lineTo(425f, 659f)
                close()
                moveTo(540f, 840f)
                lineTo(600f, 840f)
                lineTo(600f, 120f)
                lineTo(540f, 120f)
                lineTo(540f, 840f)
                close()
            }
        }.build()
        return _ArrowMenuClose!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMenuClose: ImageVector? = null
