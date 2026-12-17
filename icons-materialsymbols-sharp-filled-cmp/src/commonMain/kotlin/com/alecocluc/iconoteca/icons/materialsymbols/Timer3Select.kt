package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Timer3Select: ImageVector
    get() {
        if (_Timer3Select != null) {
            return _Timer3Select!!
        }
        _Timer3Select = ImageVector.Builder(
            name = "Timer3Select",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 760f)
                lineTo(160f, 680f)
                lineTo(421f, 680f)
                lineTo(421f, 520f)
                lineTo(162f, 520f)
                lineTo(162f, 440f)
                lineTo(421f, 440f)
                lineTo(421f, 280f)
                lineTo(160f, 280f)
                lineTo(160f, 200f)
                lineTo(501f, 200f)
                lineTo(501f, 440f)
                lineTo(461f, 480f)
                lineTo(501f, 520f)
                lineTo(501f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(600f, 760f)
                lineTo(600f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 630f)
                lineTo(600f, 630f)
                lineTo(600f, 440f)
                lineTo(840f, 440f)
                lineTo(840f, 500f)
                lineTo(660f, 500f)
                lineTo(660f, 570f)
                lineTo(840f, 570f)
                lineTo(840f, 760f)
                lineTo(600f, 760f)
                close()
            }
        }.build()
        return _Timer3Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer3Select: ImageVector? = null
