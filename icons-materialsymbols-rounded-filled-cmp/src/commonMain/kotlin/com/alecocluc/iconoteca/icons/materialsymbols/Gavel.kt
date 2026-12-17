package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Gavel: ImageVector
    get() {
        if (_Gavel != null) {
            return _Gavel!!
        }
        _Gavel = ImageVector.Builder(
            name = "Gavel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 780f)
                lineTo(610f, 780f)
                quadTo(623f, 780f, 631.5f, 788.5f)
                quadTo(640f, 797f, 640f, 810f)
                quadTo(640f, 823f, 631.5f, 831.5f)
                quadTo(623f, 840f, 610f, 840f)
                lineTo(190f, 840f)
                quadTo(177f, 840f, 168.5f, 831.5f)
                quadTo(160f, 823f, 160f, 810f)
                quadTo(160f, 797f, 168.5f, 788.5f)
                quadTo(177f, 780f, 190f, 780f)
                close()
                moveTo(340f, 586f)
                lineTo(202f, 448f)
                quadTo(185f, 431f, 184.5f, 406.5f)
                quadTo(184f, 382f, 201f, 364f)
                lineTo(230f, 334f)
                lineTo(454f, 556f)
                lineTo(424f, 586f)
                quadTo(407f, 603f, 382f, 603f)
                quadTo(357f, 603f, 340f, 586f)
                close()
                moveTo(636f, 374f)
                lineTo(414f, 150f)
                lineTo(444f, 121f)
                quadTo(462f, 104f, 486.5f, 104.5f)
                quadTo(511f, 105f, 528f, 122f)
                lineTo(666f, 260f)
                quadTo(683f, 277f, 683f, 302f)
                quadTo(683f, 327f, 666f, 344f)
                lineTo(636f, 374f)
                close()
                moveTo(817f, 779f)
                lineTo(302f, 264f)
                lineTo(344f, 222f)
                lineTo(859f, 737f)
                quadTo(868f, 746f, 868f, 758f)
                quadTo(868f, 770f, 859f, 779f)
                quadTo(850f, 788f, 838f, 788f)
                quadTo(826f, 788f, 817f, 779f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
