package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Azm: ImageVector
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
                moveTo(400f, 920f)
                lineTo(400f, 560f)
                lineTo(40f, 560f)
                lineTo(440f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 520f)
                lineTo(400f, 920f)
                close()
                moveTo(630f, 606f)
                lineTo(740f, 496f)
                lineTo(740f, 220f)
                lineTo(464f, 220f)
                lineTo(354f, 330f)
                lineTo(630f, 330f)
                lineTo(630f, 606f)
                close()
                moveTo(460f, 776f)
                lineTo(570f, 666f)
                lineTo(570f, 390f)
                lineTo(294f, 390f)
                lineTo(184f, 500f)
                lineTo(460f, 500f)
                lineTo(460f, 776f)
                close()
            }
        }.build()
        return _Azm!!
    }

@Suppress("ObjectPropertyName")
private var _Azm: ImageVector? = null
