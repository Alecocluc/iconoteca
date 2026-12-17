package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Shoppingmode: ImageVector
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
                moveTo(471f, 906f)
                lineTo(80f, 513f)
                lineTo(513f, 80f)
                lineTo(905f, 80f)
                lineTo(905f, 470f)
                lineTo(471f, 906f)
                close()
                moveTo(469f, 822f)
                lineTo(845f, 444f)
                lineTo(845f, 140f)
                lineTo(538f, 140f)
                lineTo(163f, 515f)
                lineTo(469f, 822f)
                close()
                moveTo(740f, 296f)
                quadTo(761f, 296f, 776.5f, 280.5f)
                quadTo(792f, 265f, 792f, 244f)
                quadTo(792f, 223f, 776.5f, 207.5f)
                quadTo(761f, 192f, 740f, 192f)
                quadTo(719f, 192f, 703.5f, 207.5f)
                quadTo(688f, 223f, 688f, 244f)
                quadTo(688f, 265f, 703.5f, 280.5f)
                quadTo(719f, 296f, 740f, 296f)
                close()
                moveTo(504f, 481f)
                close()
            }
        }.build()
        return _Shoppingmode!!
    }

@Suppress("ObjectPropertyName")
private var _Shoppingmode: ImageVector? = null
