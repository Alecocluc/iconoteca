package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TableChartView: ImageVector
    get() {
        if (_TableChartView != null) {
            return _TableChartView!!
        }
        _TableChartView = ImageVector.Builder(
            name = "TableChartView",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(289f, 873f)
                lineTo(247f, 831f)
                lineTo(516f, 561f)
                lineTo(656f, 701f)
                lineTo(871f, 487f)
                lineTo(913f, 529f)
                lineTo(656f, 786f)
                lineTo(516f, 646f)
                lineTo(289f, 873f)
                close()
                moveTo(140f, 840f)
                lineTo(80f, 840f)
                lineTo(80f, 100f)
                lineTo(800f, 100f)
                lineTo(800f, 390f)
                lineTo(140f, 390f)
                lineTo(140f, 840f)
                close()
            }
        }.build()
        return _TableChartView!!
    }

@Suppress("ObjectPropertyName")
private var _TableChartView: ImageVector? = null
