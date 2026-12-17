package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.UpiPay: ImageVector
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
                lineTo(605f, 514f)
                quadTo(628f, 514f, 641.5f, 499.62f)
                quadTo(655f, 485.25f, 655f, 464f)
                lineTo(655f, 407f)
                quadTo(655f, 385.75f, 641.5f, 371.37f)
                quadTo(628f, 357f, 605f, 357f)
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
                moveTo(265f, 603f)
                lineTo(365f, 603f)
                quadTo(386.25f, 603f, 400.63f, 588.62f)
                quadTo(415f, 574.25f, 415f, 553f)
                lineTo(415f, 357f)
                lineTo(365f, 357f)
                lineTo(365f, 553f)
                lineTo(265f, 553f)
                lineTo(265f, 357f)
                lineTo(215f, 357f)
                lineTo(215f, 553f)
                quadTo(215f, 574.25f, 229.38f, 588.62f)
                quadTo(243.75f, 603f, 265f, 603f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
