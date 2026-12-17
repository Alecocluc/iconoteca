package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Fastfood: ImageVector
    get() {
        if (_Fastfood != null) {
            return _Fastfood!!
        }
        _Fastfood = ImageVector.Builder(
            name = "Fastfood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 656f)
                quadTo(40f, 547f, 133f, 485f)
                quadTo(226f, 423f, 344f, 423f)
                quadTo(462f, 423f, 555f, 485f)
                quadTo(648f, 547f, 648f, 656f)
                lineTo(40f, 656f)
                close()
                moveTo(40f, 788f)
                lineTo(40f, 720f)
                lineTo(648f, 720f)
                lineTo(648f, 788f)
                lineTo(40f, 788f)
                close()
                moveTo(40f, 920f)
                lineTo(40f, 852f)
                lineTo(648f, 852f)
                lineTo(648f, 920f)
                lineTo(40f, 920f)
                close()
                moveTo(708f, 920f)
                lineTo(708f, 645f)
                quadTo(708f, 539.55f, 637.5f, 462.77f)
                quadTo(567f, 386f, 463f, 365f)
                lineTo(446f, 220f)
                lineTo(651f, 220f)
                lineTo(651f, 40f)
                lineTo(711f, 40f)
                lineTo(711f, 220f)
                lineTo(920f, 220f)
                lineTo(846f, 920f)
                lineTo(708f, 920f)
                close()
            }
        }.build()
        return _Fastfood!!
    }

@Suppress("ObjectPropertyName")
private var _Fastfood: ImageVector? = null
