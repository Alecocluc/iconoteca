package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Stat1: ImageVector
    get() {
        if (_Stat1 != null) {
            return _Stat1!!
        }
        _Stat1 = ImageVector.Builder(
            name = "Stat1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 409f)
                lineTo(303f, 586f)
                quadTo(294f, 595f, 282f, 595f)
                quadTo(270f, 595f, 261f, 586f)
                quadTo(252f, 577f, 252f, 565f)
                quadTo(252f, 553f, 261f, 544f)
                lineTo(459f, 346f)
                quadTo(464f, 341f, 469f, 339f)
                quadTo(474f, 337f, 480f, 337f)
                quadTo(486f, 337f, 491f, 339f)
                quadTo(496f, 341f, 501f, 346f)
                lineTo(699f, 544f)
                quadTo(708f, 553f, 708f, 565f)
                quadTo(708f, 577f, 699f, 586f)
                quadTo(690f, 595f, 678f, 595f)
                quadTo(666f, 595f, 657f, 586f)
                lineTo(480f, 409f)
                close()
            }
        }.build()
        return _Stat1!!
    }

@Suppress("ObjectPropertyName")
private var _Stat1: ImageVector? = null
