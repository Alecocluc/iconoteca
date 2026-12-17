package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BarChart: ImageVector
    get() {
        if (_BarChart != null) {
            return _BarChart!!
        }
        _BarChart = ImageVector.Builder(
            name = "BarChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(690f, 800f)
                quadTo(677.25f, 800f, 668.63f, 791.37f)
                quadTo(660f, 782.75f, 660f, 770f)
                lineTo(660f, 550f)
                quadTo(660f, 537.25f, 668.63f, 528.62f)
                quadTo(677.25f, 520f, 690f, 520f)
                lineTo(770f, 520f)
                quadTo(782.75f, 520f, 791.38f, 528.62f)
                quadTo(800f, 537.25f, 800f, 550f)
                lineTo(800f, 770f)
                quadTo(800f, 782.75f, 791.38f, 791.37f)
                quadTo(782.75f, 800f, 770f, 800f)
                lineTo(690f, 800f)
                close()
                moveTo(440f, 800f)
                quadTo(427.25f, 800f, 418.63f, 791.37f)
                quadTo(410f, 782.75f, 410f, 770f)
                lineTo(410f, 190f)
                quadTo(410f, 177.25f, 418.63f, 168.62f)
                quadTo(427.25f, 160f, 440f, 160f)
                lineTo(520f, 160f)
                quadTo(532.75f, 160f, 541.38f, 168.62f)
                quadTo(550f, 177.25f, 550f, 190f)
                lineTo(550f, 770f)
                quadTo(550f, 782.75f, 541.38f, 791.37f)
                quadTo(532.75f, 800f, 520f, 800f)
                lineTo(440f, 800f)
                close()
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
            }
        }.build()
        return _BarChart!!
    }

@Suppress("ObjectPropertyName")
private var _BarChart: ImageVector? = null
