package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Code: ImageVector
    get() {
        if (_Code != null) {
            return _Code!!
        }
        _Code = ImageVector.Builder(
            name = "Code",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 718f)
                lineTo(80f, 478f)
                lineTo(322f, 236f)
                lineTo(365f, 279f)
                lineTo(166f, 478f)
                lineTo(363f, 675f)
                lineTo(320f, 718f)
                close()
                moveTo(638f, 720f)
                lineTo(595f, 677f)
                lineTo(794f, 478f)
                lineTo(597f, 281f)
                lineTo(640f, 238f)
                lineTo(880f, 478f)
                lineTo(638f, 720f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
