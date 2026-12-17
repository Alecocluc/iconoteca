package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StackedBarChart: ImageVector
    get() {
        if (_StackedBarChart != null) {
            return _StackedBarChart!!
        }
        _StackedBarChart = ImageVector.Builder(
            name = "StackedBarChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 330f)
                lineTo(300f, 330f)
                lineTo(300f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(160f, 300f)
                lineTo(160f, 160f)
                lineTo(300f, 160f)
                lineTo(300f, 300f)
                lineTo(160f, 300f)
                close()
                moveTo(410f, 800f)
                lineTo(410f, 450f)
                lineTo(550f, 450f)
                lineTo(550f, 800f)
                lineTo(410f, 800f)
                close()
                moveTo(410f, 420f)
                lineTo(410f, 280f)
                lineTo(550f, 280f)
                lineTo(550f, 420f)
                lineTo(410f, 420f)
                close()
                moveTo(660f, 800f)
                lineTo(660f, 570f)
                lineTo(800f, 570f)
                lineTo(800f, 800f)
                lineTo(660f, 800f)
                close()
                moveTo(660f, 540f)
                lineTo(660f, 400f)
                lineTo(800f, 400f)
                lineTo(800f, 540f)
                lineTo(660f, 540f)
                close()
            }
        }.build()
        return _StackedBarChart!!
    }

@Suppress("ObjectPropertyName")
private var _StackedBarChart: ImageVector? = null
