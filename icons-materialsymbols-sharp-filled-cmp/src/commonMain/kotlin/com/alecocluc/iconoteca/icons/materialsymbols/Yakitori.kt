package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Yakitori: ImageVector
    get() {
        if (_Yakitori != null) {
            return _Yakitori!!
        }
        _Yakitori = ImageVector.Builder(
            name = "Yakitori",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(858f, 900f)
                lineTo(678f, 720f)
                lineTo(531f, 868f)
                lineTo(371f, 708f)
                lineTo(430f, 648f)
                lineTo(355f, 573f)
                lineTo(296f, 632f)
                lineTo(136f, 472f)
                lineTo(195f, 413f)
                lineTo(77f, 295f)
                lineTo(166f, 207f)
                lineTo(60f, 102f)
                lineTo(103f, 60f)
                lineTo(208f, 166f)
                lineTo(296f, 77f)
                lineTo(414f, 195f)
                lineTo(472f, 136f)
                lineTo(634f, 297f)
                lineTo(575f, 355f)
                lineTo(649f, 430f)
                lineTo(708f, 371f)
                lineTo(869f, 531f)
                lineTo(721f, 678f)
                lineTo(900f, 858f)
                lineTo(858f, 900f)
                close()
            }
        }.build()
        return _Yakitori!!
    }

@Suppress("ObjectPropertyName")
private var _Yakitori: ImageVector? = null
