package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ChartData: ImageVector
    get() {
        if (_ChartData != null) {
            return _ChartData!!
        }
        _ChartData = ImageVector.Builder(
            name = "ChartData",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(296f, 626f)
                lineTo(418f, 504f)
                lineTo(498f, 584f)
                lineTo(650f, 433f)
                lineTo(650f, 510f)
                lineTo(710f, 510f)
                lineTo(710f, 330f)
                lineTo(530f, 330f)
                lineTo(530f, 390f)
                lineTo(607f, 390f)
                lineTo(498f, 499f)
                lineTo(418f, 419f)
                lineTo(254f, 584f)
                lineTo(296f, 626f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _ChartData!!
    }

@Suppress("ObjectPropertyName")
private var _ChartData: ImageVector? = null
