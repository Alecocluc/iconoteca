package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PivotTableChart: ImageVector
    get() {
        if (_PivotTableChart != null) {
            return _PivotTableChart!!
        }
        _PivotTableChart = ImageVector.Builder(
            name = "PivotTableChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 320f)
                lineTo(380f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 320f)
                lineTo(380f, 320f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 380f)
                lineTo(320f, 380f)
                lineTo(320f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 320f)
                lineTo(120f, 120f)
                lineTo(320f, 120f)
                lineTo(320f, 320f)
                lineTo(120f, 320f)
                close()
                moveTo(515f, 880f)
                lineTo(361f, 726f)
                lineTo(515f, 572f)
                lineTo(558f, 615f)
                lineTo(477f, 696f)
                lineTo(696f, 696f)
                lineTo(696f, 477f)
                lineTo(615f, 558f)
                lineTo(572f, 515f)
                lineTo(726f, 361f)
                lineTo(880f, 515f)
                lineTo(837f, 558f)
                lineTo(756f, 477f)
                lineTo(756f, 756f)
                lineTo(477f, 756f)
                lineTo(558f, 837f)
                lineTo(515f, 880f)
                close()
            }
        }.build()
        return _PivotTableChart!!
    }

@Suppress("ObjectPropertyName")
private var _PivotTableChart: ImageVector? = null
