package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PivotTableChart: ImageVector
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
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 320f)
                lineTo(380f, 320f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 380f)
                lineTo(320f, 380f)
                lineTo(320f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(120f, 320f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(320f, 120f)
                lineTo(320f, 320f)
                lineTo(120f, 320f)
                close()
                moveTo(515f, 880f)
                lineTo(361f, 726f)
                lineTo(515f, 572f)
                lineTo(558f, 615f)
                lineTo(477f, 696f)
                lineTo(599f, 696f)
                quadTo(641f, 696f, 668.5f, 668.5f)
                quadTo(696f, 641f, 696f, 599f)
                lineTo(696f, 477f)
                lineTo(615f, 558f)
                lineTo(572f, 515f)
                lineTo(726f, 361f)
                lineTo(880f, 515f)
                lineTo(837f, 558f)
                lineTo(756f, 477f)
                lineTo(756f, 599f)
                quadTo(756f, 665f, 710f, 710.5f)
                quadTo(664f, 756f, 599f, 756f)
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
