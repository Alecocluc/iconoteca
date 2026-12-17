package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Beenhere: ImageVector
    get() {
        if (_Beenhere != null) {
            return _Beenhere!!
        }
        _Beenhere = ImageVector.Builder(
            name = "Beenhere",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 920f)
                lineTo(184f, 698f)
                quadTo(173f, 690f, 166.5f, 677f)
                quadTo(160f, 664f, 160f, 650f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 650f)
                quadTo(800f, 664f, 793.5f, 677f)
                quadTo(787f, 690f, 776f, 698f)
                lineTo(480f, 920f)
                close()
                moveTo(438f, 600f)
                lineTo(664f, 374f)
                lineTo(621f, 332f)
                lineTo(437f, 516f)
                lineTo(338f, 417f)
                lineTo(296f, 459f)
                lineTo(438f, 600f)
                close()
            }
        }.build()
        return _Beenhere!!
    }

@Suppress("ObjectPropertyName")
private var _Beenhere: ImageVector? = null
