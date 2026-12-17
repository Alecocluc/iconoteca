package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Azm: ImageVector
    get() {
        if (_Azm != null) {
            return _Azm!!
        }
        _Azm = ImageVector.Builder(
            name = "Azm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(630f, 690f)
                lineTo(800f, 520f)
                lineTo(800f, 160f)
                lineTo(440f, 160f)
                lineTo(270f, 330f)
                lineTo(630f, 330f)
                lineTo(630f, 690f)
                close()
                moveTo(400f, 920f)
                lineTo(570f, 750f)
                lineTo(570f, 390f)
                lineTo(210f, 390f)
                lineTo(40f, 560f)
                lineTo(400f, 560f)
                lineTo(400f, 920f)
                close()
            }
        }.build()
        return _Azm!!
    }

@Suppress("ObjectPropertyName")
private var _Azm: ImageVector? = null
