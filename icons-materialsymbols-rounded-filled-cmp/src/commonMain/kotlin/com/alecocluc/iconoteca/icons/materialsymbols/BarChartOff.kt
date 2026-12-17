package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BarChartOff: ImageVector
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
                moveTo(190f, 800f)
                quadTo(177.25f, 800f, 168.63f, 791.37f)
                quadTo(160f, 782.75f, 160f, 770f)
                lineTo(160f, 390f)
                quadTo(160f, 377.25f, 168.63f, 368.62f)
                quadTo(177.25f, 360f, 190f, 360f)
                lineTo(270f, 360f)
                quadTo(282.75f, 360f, 291.38f, 368.62f)
                quadTo(300f, 377.25f, 300f, 390f)
                lineTo(300f, 770f)
                quadTo(300f, 782.75f, 291.38f, 791.37f)
                quadTo(282.75f, 800f, 270f, 800f)
                lineTo(190f, 800f)
                close()
                moveTo(440f, 800f)
                quadTo(427.25f, 800f, 418.63f, 791.37f)
                quadTo(410f, 782.75f, 410f, 770f)
                lineTo(410f, 410f)
                lineTo(550f, 550f)
                lineTo(550f, 770f)
                quadTo(550f, 782.75f, 541.38f, 791.37f)
                quadTo(532.75f, 800f, 520f, 800f)
                lineTo(440f, 800f)
                close()
                moveTo(550f, 464f)
                lineTo(410f, 324f)
                lineTo(410f, 190f)
                quadTo(410f, 177.25f, 418.63f, 168.62f)
                quadTo(427.25f, 160f, 440f, 160f)
                lineTo(520f, 160f)
                quadTo(532.75f, 160f, 541.38f, 168.62f)
                quadTo(550f, 177.25f, 550f, 190f)
                lineTo(550f, 464f)
                close()
                moveTo(800f, 714f)
                lineTo(660f, 574f)
                lineTo(660f, 520f)
                lineTo(770f, 520f)
                quadTo(782.75f, 520f, 791.38f, 528.62f)
                quadTo(800f, 537.25f, 800f, 550f)
                lineTo(800f, 714f)
                close()
                moveTo(792f, 877f)
                lineTo(82f, 168f)
                quadTo(73f, 158.93f, 73.5f, 146.47f)
                quadTo(74f, 134f, 83.05f, 125f)
                quadTo(92.11f, 116f, 104.55f, 116f)
                quadTo(117f, 116f, 126f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
            }
        }.build()
        return _BarChartOff!!
    }

@Suppress("ObjectPropertyName")
private var _BarChartOff: ImageVector? = null
