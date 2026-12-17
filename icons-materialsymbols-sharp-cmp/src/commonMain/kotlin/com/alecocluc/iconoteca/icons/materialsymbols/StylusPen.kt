package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.StylusPen: ImageVector
    get() {
        if (_StylusPen != null) {
            return _StylusPen!!
        }
        _StylusPen = ImageVector.Builder(
            name = "StylusPen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243f, 634f)
                lineTo(342f, 275f)
                lineTo(408f, 275f)
                lineTo(408f, 215f)
                lineTo(467f, 80f)
                lineTo(493f, 80f)
                lineTo(552f, 215f)
                lineTo(552f, 275f)
                lineTo(618f, 275f)
                lineTo(717f, 634f)
                lineTo(243f, 634f)
                close()
                moveTo(322f, 574f)
                lineTo(638f, 574f)
                lineTo(573f, 335f)
                lineTo(387f, 335f)
                lineTo(322f, 574f)
                close()
                moveTo(160f, 840f)
                lineTo(199f, 734f)
                lineTo(761f, 734f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(322f, 574f)
                lineTo(638f, 574f)
                lineTo(322f, 574f)
                close()
            }
        }.build()
        return _StylusPen!!
    }

@Suppress("ObjectPropertyName")
private var _StylusPen: ImageVector? = null
