package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Shoppingmode: ImageVector
    get() {
        if (_Shoppingmode != null) {
            return _Shoppingmode!!
        }
        _Shoppingmode = ImageVector.Builder(
            name = "Shoppingmode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(446f, 880f)
                quadTo(434f, 880f, 422.5f, 876f)
                quadTo(411f, 872f, 403f, 863f)
                lineTo(97f, 556f)
                quadTo(88f, 548f, 83.5f, 536.5f)
                quadTo(79f, 525f, 79f, 514f)
                quadTo(79f, 503f, 83.5f, 491.5f)
                quadTo(88f, 480f, 97f, 471f)
                lineTo(470f, 98f)
                quadTo(478f, 90f, 489.5f, 85f)
                quadTo(501f, 80f, 513f, 80f)
                lineTo(820f, 80f)
                quadTo(845f, 80f, 862.5f, 97.5f)
                quadTo(880f, 115f, 880f, 140f)
                lineTo(880f, 446f)
                quadTo(880f, 458f, 875f, 469f)
                quadTo(870f, 480f, 862f, 488f)
                lineTo(488f, 863f)
                quadTo(480f, 872f, 468.5f, 876f)
                quadTo(457f, 880f, 446f, 880f)
                close()
                moveTo(715f, 296f)
                quadTo(736f, 296f, 751.5f, 280.5f)
                quadTo(767f, 265f, 767f, 244f)
                quadTo(767f, 223f, 751.5f, 207.5f)
                quadTo(736f, 192f, 715f, 192f)
                quadTo(694f, 192f, 678.5f, 207.5f)
                quadTo(663f, 223f, 663f, 244f)
                quadTo(663f, 265f, 678.5f, 280.5f)
                quadTo(694f, 296f, 715f, 296f)
                close()
            }
        }.build()
        return _Shoppingmode!!
    }

@Suppress("ObjectPropertyName")
private var _Shoppingmode: ImageVector? = null
