package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FilterAlt: ImageVector
    get() {
        if (_FilterAlt != null) {
            return _FilterAlt!!
        }
        _FilterAlt = ImageVector.Builder(
            name = "FilterAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 800f)
                lineTo(400f, 520f)
                lineTo(118f, 160f)
                lineTo(842f, 160f)
                lineTo(560f, 520f)
                lineTo(560f, 800f)
                lineTo(400f, 800f)
                close()
                moveTo(480f, 524f)
                lineTo(720f, 220f)
                lineTo(240f, 220f)
                lineTo(480f, 524f)
                close()
                moveTo(480f, 524f)
                close()
            }
        }.build()
        return _FilterAlt!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAlt: ImageVector? = null
