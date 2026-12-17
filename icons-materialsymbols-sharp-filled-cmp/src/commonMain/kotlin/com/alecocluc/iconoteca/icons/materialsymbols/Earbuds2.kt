package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Earbuds2: ImageVector
    get() {
        if (_Earbuds2 != null) {
            return _Earbuds2!!
        }
        _Earbuds2 = ImageVector.Builder(
            name = "Earbuds2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(657f, 920f)
                lineTo(657f, 490f)
                lineTo(920f, 490f)
                lineTo(920f, 715f)
                lineTo(840f, 715f)
                lineTo(840f, 920f)
                lineTo(657f, 920f)
                close()
                moveTo(486f, 756f)
                quadTo(420.9f, 756f, 374.95f, 712.03f)
                quadTo(329f, 668.05f, 329f, 603.05f)
                quadTo(329f, 539f, 374.95f, 494.5f)
                quadTo(420.9f, 450f, 486f, 450f)
                lineTo(557f, 450f)
                lineTo(557f, 756f)
                lineTo(486f, 756f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 305f)
                lineTo(40f, 305f)
                lineTo(40f, 80f)
                lineTo(303f, 80f)
                lineTo(303f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(403f, 346f)
                lineTo(403f, 40f)
                lineTo(474f, 40f)
                quadTo(538.14f, 40f, 584.57f, 84.46f)
                quadTo(631f, 128.92f, 631f, 192.98f)
                quadTo(631f, 258f, 584.57f, 302f)
                quadTo(538.14f, 346f, 474f, 346f)
                lineTo(403f, 346f)
                close()
            }
        }.build()
        return _Earbuds2!!
    }

@Suppress("ObjectPropertyName")
private var _Earbuds2: ImageVector? = null
