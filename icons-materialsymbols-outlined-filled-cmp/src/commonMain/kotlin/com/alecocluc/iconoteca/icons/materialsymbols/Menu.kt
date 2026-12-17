package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Menu: ImageVector
    get() {
        if (_Menu != null) {
            return _Menu!!
        }
        _Menu = ImageVector.Builder(
            name = "Menu",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 720f)
                lineTo(120f, 660f)
                lineTo(840f, 660f)
                lineTo(840f, 720f)
                lineTo(120f, 720f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _Menu!!
    }

@Suppress("ObjectPropertyName")
private var _Menu: ImageVector? = null
