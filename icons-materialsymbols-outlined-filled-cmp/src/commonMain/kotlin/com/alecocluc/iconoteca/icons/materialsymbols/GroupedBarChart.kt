package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GroupedBarChart: ImageVector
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
                moveTo(160f, 800f)
                lineTo(160f, 320f)
                lineTo(300f, 320f)
                lineTo(300f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(370f, 800f)
                lineTo(370f, 520f)
                lineTo(510f, 520f)
                lineTo(510f, 800f)
                lineTo(370f, 800f)
                close()
                moveTo(660f, 800f)
                lineTo(660f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 800f)
                lineTo(660f, 800f)
                close()
            }
        }.build()
        return _GroupedBarChart!!
    }

@Suppress("ObjectPropertyName")
private var _GroupedBarChart: ImageVector? = null
