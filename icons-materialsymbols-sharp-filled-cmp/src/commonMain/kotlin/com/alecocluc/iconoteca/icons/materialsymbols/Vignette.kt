package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Vignette: ImageVector
    get() {
        if (_Vignette != null) {
            return _Vignette!!
        }
        _Vignette = ImageVector.Builder(
            name = "Vignette",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(652.82f, 593.5f)
                quadTo(725f, 546f, 725f, 480f)
                quadTo(725f, 414f, 652.82f, 366.5f)
                quadTo(580.63f, 319f, 481f, 319f)
                quadTo(381.37f, 319f, 309.18f, 366.5f)
                quadTo(237f, 414f, 237f, 480f)
                quadTo(237f, 546f, 309.18f, 593.5f)
                quadTo(381.37f, 641f, 481f, 641f)
                quadTo(580.63f, 641f, 652.82f, 593.5f)
                close()
            }
        }.build()
        return _Vignette!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette: ImageVector? = null
