package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Vignette2: ImageVector
    get() {
        if (_Vignette2 != null) {
            return _Vignette2!!
        }
        _Vignette2 = ImageVector.Builder(
            name = "Vignette2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(650f, 650f)
                quadTo(720f, 580f, 720f, 480f)
                quadTo(720f, 380f, 650f, 310f)
                quadTo(580f, 240f, 480f, 240f)
                quadTo(380f, 240f, 310f, 310f)
                quadTo(240f, 380f, 240f, 480f)
                quadTo(240f, 580f, 310f, 650f)
                quadTo(380f, 720f, 480f, 720f)
                quadTo(580f, 720f, 650f, 650f)
                close()
            }
        }.build()
        return _Vignette2!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette2: ImageVector? = null
