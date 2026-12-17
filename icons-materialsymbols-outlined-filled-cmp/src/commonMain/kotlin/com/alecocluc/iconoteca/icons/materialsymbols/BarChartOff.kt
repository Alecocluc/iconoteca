package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BarChartOff: ImageVector
    get() {
        if (_BarChartOff != null) {
            return _BarChartOff!!
        }
        _BarChartOff = ImageVector.Builder(
            name = "BarChartOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 360f)
                lineTo(300f, 360f)
                lineTo(300f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(410f, 800f)
                lineTo(410f, 410f)
                lineTo(550f, 550f)
                lineTo(550f, 800f)
                lineTo(410f, 800f)
                close()
                moveTo(550f, 464f)
                lineTo(410f, 324f)
                lineTo(410f, 160f)
                lineTo(550f, 160f)
                lineTo(550f, 464f)
                close()
                moveTo(800f, 714f)
                lineTo(660f, 574f)
                lineTo(660f, 520f)
                lineTo(800f, 520f)
                lineTo(800f, 714f)
                close()
                moveTo(813f, 899f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
            }
        }.build()
        return _BarChartOff!!
    }

@Suppress("ObjectPropertyName")
private var _BarChartOff: ImageVector? = null
