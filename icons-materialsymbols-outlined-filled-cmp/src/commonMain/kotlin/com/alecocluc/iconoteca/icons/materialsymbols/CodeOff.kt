package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CodeOff: ImageVector
    get() {
        if (_CodeOff != null) {
            return _CodeOff!!
        }
        _CodeOff = ImageVector.Builder(
            name = "CodeOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(279f, 365f)
                lineTo(166f, 478f)
                lineTo(363f, 675f)
                lineTo(320f, 718f)
                lineTo(80f, 478f)
                lineTo(236f, 322f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(722f, 636f)
                lineTo(679f, 593f)
                lineTo(794f, 478f)
                lineTo(597f, 281f)
                lineTo(640f, 238f)
                lineTo(880f, 478f)
                lineTo(722f, 636f)
                close()
            }
        }.build()
        return _CodeOff!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff: ImageVector? = null
