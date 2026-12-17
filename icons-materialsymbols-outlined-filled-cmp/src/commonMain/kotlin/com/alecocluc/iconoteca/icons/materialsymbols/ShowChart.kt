package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShowChart: ImageVector
    get() {
        if (_ShowChart != null) {
            return _ShowChart!!
        }
        _ShowChart = ImageVector.Builder(
            name = "ShowChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(126f, 740f)
                lineTo(80f, 694f)
                lineTo(380f, 394f)
                lineTo(540f, 555f)
                lineTo(838f, 220f)
                lineTo(880f, 261f)
                lineTo(540f, 645f)
                lineTo(380f, 486f)
                lineTo(126f, 740f)
                close()
            }
        }.build()
        return _ShowChart!!
    }

@Suppress("ObjectPropertyName")
private var _ShowChart: ImageVector? = null
