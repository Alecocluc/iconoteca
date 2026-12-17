package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FilterListOff: ImageVector
    get() {
        if (_FilterListOff != null) {
            return _FilterListOff!!
        }
        _FilterListOff = ImageVector.Builder(
            name = "FilterListOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(595f, 510f)
                lineTo(535f, 450f)
                lineTo(720f, 450f)
                lineTo(720f, 510f)
                lineTo(595f, 510f)
                close()
                moveTo(385f, 300f)
                lineTo(325f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 300f)
                lineTo(385f, 300f)
                close()
                moveTo(400f, 720f)
                lineTo(400f, 660f)
                lineTo(560f, 660f)
                lineTo(560f, 720f)
                lineTo(400f, 720f)
                close()
                moveTo(240f, 510f)
                lineTo(240f, 450f)
                lineTo(424f, 450f)
                lineTo(424f, 510f)
                lineTo(240f, 510f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(214f, 240f)
                lineTo(214f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _FilterListOff!!
    }

@Suppress("ObjectPropertyName")
private var _FilterListOff: ImageVector? = null
