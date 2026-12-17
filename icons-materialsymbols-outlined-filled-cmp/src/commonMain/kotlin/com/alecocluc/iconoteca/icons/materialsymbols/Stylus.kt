package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stylus: ImageVector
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
                moveTo(167f, 840f)
                quadTo(146f, 845f, 130.5f, 829.5f)
                quadTo(115f, 814f, 120f, 793f)
                lineTo(156f, 624f)
                lineTo(336f, 804f)
                lineTo(167f, 840f)
                close()
                moveTo(388f, 770f)
                lineTo(190f, 572f)
                lineTo(633f, 129f)
                quadTo(650f, 112f, 675f, 112f)
                quadTo(700f, 112f, 717f, 129f)
                lineTo(831f, 243f)
                quadTo(848f, 260f, 848f, 285f)
                quadTo(848f, 310f, 831f, 327f)
                lineTo(388f, 770f)
                close()
            }
        }.build()
        return _Stylus!!
    }

@Suppress("ObjectPropertyName")
private var _Stylus: ImageVector? = null
