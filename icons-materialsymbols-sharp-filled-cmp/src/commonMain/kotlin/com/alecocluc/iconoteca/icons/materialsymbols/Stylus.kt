package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Stylus: ImageVector
    get() {
        if (_Stylus != null) {
            return _Stylus!!
        }
        _Stylus = ImageVector.Builder(
            name = "Stylus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(336f, 804f)
                lineTo(108f, 852f)
                lineTo(156f, 624f)
                lineTo(336f, 804f)
                close()
                moveTo(388f, 770f)
                lineTo(190f, 572f)
                lineTo(675f, 87f)
                lineTo(873f, 285f)
                lineTo(388f, 770f)
                close()
            }
        }.build()
        return _Stylus!!
    }

@Suppress("ObjectPropertyName")
private var _Stylus: ImageVector? = null
