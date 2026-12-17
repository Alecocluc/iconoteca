package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Shoppingmode: ImageVector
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
                moveTo(446.75f, 880f)
                quadTo(435.5f, 880f, 424.25f, 875.75f)
                quadTo(413f, 871.5f, 404f, 863f)
                lineTo(98f, 556f)
                quadTo(89f, 548f, 84.5f, 536.5f)
                quadTo(80f, 525f, 80f, 513.75f)
                quadTo(80f, 502.5f, 84.3f, 491.25f)
                quadTo(88.61f, 480f, 98f, 471f)
                lineTo(471f, 98f)
                quadTo(479.3f, 89.75f, 490.61f, 84.87f)
                quadTo(501.93f, 80f, 514f, 80f)
                lineTo(821f, 80f)
                quadTo(845.75f, 80f, 863.38f, 97.62f)
                quadTo(881f, 115.25f, 881f, 140f)
                lineTo(881f, 446f)
                quadTo(881f, 458.09f, 876f, 469.04f)
                quadTo(871f, 480f, 863f, 488f)
                lineTo(489f, 863f)
                quadTo(480f, 871f, 469f, 875.5f)
                quadTo(458f, 880f, 446.75f, 880f)
                close()
                moveTo(445f, 822f)
                lineTo(821f, 444f)
                lineTo(821f, 140f)
                lineTo(514f, 140f)
                lineTo(139f, 515f)
                lineTo(445f, 822f)
                close()
                moveTo(716f, 296f)
                quadTo(737f, 296f, 752.5f, 280.5f)
                quadTo(768f, 265f, 768f, 244f)
                quadTo(768f, 223f, 752.5f, 207.5f)
                quadTo(737f, 192f, 716f, 192f)
                quadTo(695f, 192f, 679.5f, 207.5f)
                quadTo(664f, 223f, 664f, 244f)
                quadTo(664f, 265f, 679.5f, 280.5f)
                quadTo(695f, 296f, 716f, 296f)
                close()
                moveTo(480f, 481f)
                close()
            }
        }.build()
        return _Shoppingmode!!
    }

@Suppress("ObjectPropertyName")
private var _Shoppingmode: ImageVector? = null
