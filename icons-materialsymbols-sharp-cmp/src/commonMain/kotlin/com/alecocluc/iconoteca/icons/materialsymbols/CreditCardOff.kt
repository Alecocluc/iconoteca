package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CreditCardOff: ImageVector
    get() {
        if (_CreditCardOff != null) {
            return _CreditCardOff!!
        }
        _CreditCardOff = ImageVector.Builder(
            name = "CreditCardOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 794f)
                lineTo(820f, 734f)
                lineTo(820f, 458f)
                lineTo(544f, 458f)
                lineTo(415f, 329f)
                lineTo(820f, 329f)
                lineTo(820f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 794f)
                close()
                moveTo(401f, 486f)
                close()
                moveTo(563f, 477f)
                close()
                moveTo(372f, 458f)
                lineTo(140f, 458f)
                lineTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(372f, 458f)
                close()
                moveTo(813f, 899f)
                lineTo(714f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 329f)
                lineTo(243f, 329f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
            }
        }.build()
        return _CreditCardOff!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardOff: ImageVector? = null
