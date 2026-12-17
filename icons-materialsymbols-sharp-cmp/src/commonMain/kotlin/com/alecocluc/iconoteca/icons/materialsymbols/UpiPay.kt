package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.UpiPay: ImageVector
    get() {
        if (_UpiPay != null) {
            return _UpiPay!!
        }
        _UpiPay = ImageVector.Builder(
            name = "UpiPay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(455f, 603f)
                lineTo(505f, 603f)
                lineTo(505f, 514f)
                lineTo(655f, 514f)
                lineTo(655f, 357f)
                lineTo(455f, 357f)
                lineTo(455f, 603f)
                close()
                moveTo(695f, 603f)
                lineTo(745f, 603f)
                lineTo(745f, 357f)
                lineTo(695f, 357f)
                lineTo(695f, 603f)
                close()
                moveTo(505f, 464f)
                lineTo(505f, 407f)
                lineTo(605f, 407f)
                lineTo(605f, 464f)
                lineTo(505f, 464f)
                close()
                moveTo(215f, 603f)
                lineTo(415f, 603f)
                lineTo(415f, 357f)
                lineTo(365f, 357f)
                lineTo(365f, 553f)
                lineTo(265f, 553f)
                lineTo(265f, 357f)
                lineTo(215f, 357f)
                lineTo(215f, 603f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _UpiPay!!
    }

@Suppress("ObjectPropertyName")
private var _UpiPay: ImageVector? = null
