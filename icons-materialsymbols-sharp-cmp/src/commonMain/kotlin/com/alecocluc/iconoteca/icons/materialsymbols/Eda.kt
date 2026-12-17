package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Eda: ImageVector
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
                moveTo(287f, 470f)
                lineTo(287f, 80f)
                lineTo(347f, 80f)
                lineTo(347f, 470f)
                lineTo(287f, 470f)
                close()
                moveTo(453f, 470f)
                lineTo(453f, 40f)
                lineTo(513f, 40f)
                lineTo(513f, 470f)
                lineTo(453f, 470f)
                close()
                moveTo(620f, 658f)
                lineTo(620f, 120f)
                lineTo(680f, 120f)
                lineTo(680f, 623f)
                lineTo(620f, 658f)
                close()
                moveTo(180f, 860f)
                lineTo(577f, 860f)
                lineTo(827f, 609f)
                lineTo(483f, 810f)
                lineTo(355f, 640f)
                lineTo(180f, 640f)
                lineTo(180f, 860f)
                close()
                moveTo(120f, 920f)
                lineTo(120f, 580f)
                lineTo(384.92f, 580f)
                lineTo(497f, 730f)
                lineTo(680f, 623f)
                lineTo(825f, 539f)
                lineTo(916f, 607f)
                lineTo(603f, 920f)
                lineTo(120f, 920f)
                close()
                moveTo(180f, 580f)
                lineTo(120f, 580f)
                lineTo(120f, 160f)
                lineTo(180f, 160f)
                lineTo(180f, 580f)
                close()
                moveTo(180f, 470f)
                lineTo(620f, 470f)
                lineTo(180f, 470f)
                close()
                moveTo(180f, 860f)
                lineTo(577f, 860f)
                lineTo(180f, 860f)
                close()
            }
        }.build()
        return _Eda!!
    }

@Suppress("ObjectPropertyName")
private var _Eda: ImageVector? = null
