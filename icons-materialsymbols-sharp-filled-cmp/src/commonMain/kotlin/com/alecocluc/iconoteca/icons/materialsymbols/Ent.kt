package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Ent: ImageVector
    get() {
        if (_Ent != null) {
            return _Ent!!
        }
        _Ent = ImageVector.Builder(
            name = "Ent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 880f)
                lineTo(240f, 708f)
                quadTo(183f, 656f, 151.5f, 586.5f)
                quadTo(120f, 517f, 120f, 440f)
                quadTo(120f, 290f, 225f, 185f)
                quadTo(330f, 80f, 480f, 80f)
                quadTo(605f, 80f, 701.5f, 153.5f)
                quadTo(798f, 227f, 827f, 345f)
                lineTo(891f, 600f)
                lineTo(760f, 600f)
                lineTo(760f, 800f)
                lineTo(600f, 800f)
                lineTo(600f, 880f)
                lineTo(434f, 880f)
                lineTo(460f, 630f)
                lineTo(590f, 630f)
                lineTo(590f, 570f)
                lineTo(466f, 570f)
                lineTo(477f, 470f)
                lineTo(670f, 470f)
                lineTo(670f, 410f)
                lineTo(422f, 410f)
                lineTo(374f, 880f)
                lineTo(240f, 880f)
                close()
            }
        }.build()
        return _Ent!!
    }

@Suppress("ObjectPropertyName")
private var _Ent: ImageVector? = null
