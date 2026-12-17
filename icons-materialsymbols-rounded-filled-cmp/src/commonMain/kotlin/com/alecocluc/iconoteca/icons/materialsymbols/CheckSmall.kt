package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CheckSmall: ImageVector
    get() {
        if (_CheckSmall != null) {
            return _CheckSmall!!
        }
        _CheckSmall = ImageVector.Builder(
            name = "CheckSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(407f, 558f)
                lineTo(657f, 308f)
                quadTo(666f, 299f, 678f, 299f)
                quadTo(690f, 299f, 699f, 308f)
                quadTo(708f, 317f, 708f, 329f)
                quadTo(708f, 341f, 699f, 350f)
                lineTo(428f, 621f)
                quadTo(419f, 630f, 407f, 630f)
                quadTo(395f, 630f, 386f, 621f)
                lineTo(275f, 510f)
                quadTo(266f, 501f, 266f, 489f)
                quadTo(266f, 477f, 275f, 468f)
                quadTo(284f, 459f, 296f, 459f)
                quadTo(308f, 459f, 317f, 468f)
                lineTo(407f, 558f)
                close()
            }
        }.build()
        return _CheckSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSmall: ImageVector? = null
