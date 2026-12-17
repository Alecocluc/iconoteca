package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Eda: ImageVector
    get() {
        if (_Eda != null) {
            return _Eda!!
        }
        _Eda = ImageVector.Builder(
            name = "Eda",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 920f)
                lineTo(120f, 640f)
                lineTo(355f, 640f)
                lineTo(483f, 810f)
                lineTo(649f, 643f)
                lineTo(824f, 539f)
                lineTo(916f, 607f)
                lineTo(603f, 920f)
                lineTo(120f, 920f)
                close()
                moveTo(287f, 470f)
                lineTo(287f, 80f)
                lineTo(347f, 80f)
                lineTo(347f, 470f)
                lineTo(453.5f, 470f)
                lineTo(453.5f, 40f)
                lineTo(513f, 40f)
                lineTo(513f, 470f)
                lineTo(619.5f, 470f)
                lineTo(619.5f, 120f)
                lineTo(680f, 120f)
                lineTo(680f, 528f)
                lineTo(488f, 719f)
                lineTo(385f, 580f)
                lineTo(120f, 580f)
                lineTo(120f, 160f)
                lineTo(180f, 160f)
                lineTo(180f, 470f)
                lineTo(287f, 470f)
                close()
            }
        }.build()
        return _Eda!!
    }

@Suppress("ObjectPropertyName")
private var _Eda: ImageVector? = null
