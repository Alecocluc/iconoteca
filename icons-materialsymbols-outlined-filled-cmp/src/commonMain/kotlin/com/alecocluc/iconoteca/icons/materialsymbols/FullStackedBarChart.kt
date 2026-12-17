package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FullStackedBarChart: ImageVector
    get() {
        if (_FullStackedBarChart != null) {
            return _FullStackedBarChart!!
        }
        _FullStackedBarChart = ImageVector.Builder(
            name = "FullStackedBarChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 670f)
                lineTo(300f, 670f)
                lineTo(300f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(160f, 640f)
                lineTo(160f, 500f)
                lineTo(300f, 500f)
                lineTo(300f, 640f)
                lineTo(160f, 640f)
                close()
                moveTo(160f, 470f)
                lineTo(160f, 160f)
                lineTo(300f, 160f)
                lineTo(300f, 470f)
                lineTo(160f, 470f)
                close()
                moveTo(410f, 800f)
                lineTo(410f, 500f)
                lineTo(550f, 500f)
                lineTo(550f, 800f)
                lineTo(410f, 800f)
                close()
                moveTo(410f, 470f)
                lineTo(410f, 330f)
                lineTo(550f, 330f)
                lineTo(550f, 470f)
                lineTo(410f, 470f)
                close()
                moveTo(410f, 300f)
                lineTo(410f, 160f)
                lineTo(550f, 160f)
                lineTo(550f, 300f)
                lineTo(410f, 300f)
                close()
                moveTo(660f, 800f)
                lineTo(660f, 700f)
                lineTo(800f, 700f)
                lineTo(800f, 800f)
                lineTo(660f, 800f)
                close()
                moveTo(660f, 670f)
                lineTo(660f, 530f)
                lineTo(800f, 530f)
                lineTo(800f, 670f)
                lineTo(660f, 670f)
                close()
                moveTo(660f, 500f)
                lineTo(660f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 500f)
                lineTo(660f, 500f)
                close()
            }
        }.build()
        return _FullStackedBarChart!!
    }

@Suppress("ObjectPropertyName")
private var _FullStackedBarChart: ImageVector? = null
