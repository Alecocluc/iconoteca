package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GroupedBarChart: ImageVector
    get() {
        if (_GroupedBarChart != null) {
            return _GroupedBarChart!!
        }
        _GroupedBarChart = ImageVector.Builder(
            name = "GroupedBarChart",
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
                lineTo(160f, 350f)
                quadTo(160f, 337.25f, 168.63f, 328.62f)
                quadTo(177.25f, 320f, 190f, 320f)
                lineTo(270f, 320f)
                quadTo(282.75f, 320f, 291.38f, 328.62f)
                quadTo(300f, 337.25f, 300f, 350f)
                lineTo(300f, 770f)
                quadTo(300f, 782.75f, 291.38f, 791.37f)
                quadTo(282.75f, 800f, 270f, 800f)
                lineTo(190f, 800f)
                close()
                moveTo(400f, 800f)
                quadTo(387.25f, 800f, 378.63f, 791.37f)
                quadTo(370f, 782.75f, 370f, 770f)
                lineTo(370f, 550f)
                quadTo(370f, 537.25f, 378.63f, 528.62f)
                quadTo(387.25f, 520f, 400f, 520f)
                lineTo(480f, 520f)
                quadTo(492.75f, 520f, 501.38f, 528.62f)
                quadTo(510f, 537.25f, 510f, 550f)
                lineTo(510f, 770f)
                quadTo(510f, 782.75f, 501.38f, 791.37f)
                quadTo(492.75f, 800f, 480f, 800f)
                lineTo(400f, 800f)
                close()
                moveTo(690f, 800f)
                quadTo(677.25f, 800f, 668.63f, 791.37f)
                quadTo(660f, 782.75f, 660f, 770f)
                lineTo(660f, 190f)
                quadTo(660f, 177.25f, 668.63f, 168.62f)
                quadTo(677.25f, 160f, 690f, 160f)
                lineTo(770f, 160f)
                quadTo(782.75f, 160f, 791.38f, 168.62f)
                quadTo(800f, 177.25f, 800f, 190f)
                lineTo(800f, 770f)
                quadTo(800f, 782.75f, 791.38f, 791.37f)
                quadTo(782.75f, 800f, 770f, 800f)
                lineTo(690f, 800f)
                close()
            }
        }.build()
        return _GroupedBarChart!!
    }

@Suppress("ObjectPropertyName")
private var _GroupedBarChart: ImageVector? = null
