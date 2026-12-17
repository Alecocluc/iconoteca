package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PivotTableChart: ImageVector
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
                moveTo(477f, 756f)
                lineTo(537f, 816f)
                quadTo(546f, 825f, 546f, 837f)
                quadTo(546f, 849f, 537f, 858f)
                quadTo(528f, 867f, 515.5f, 867f)
                quadTo(503f, 867f, 494f, 858f)
                lineTo(382f, 747f)
                quadTo(373f, 738f, 373f, 726f)
                quadTo(373f, 714f, 382f, 705f)
                lineTo(494f, 593f)
                quadTo(503f, 584f, 515.5f, 584f)
                quadTo(528f, 584f, 537f, 593f)
                quadTo(546f, 602f, 546f, 614.5f)
                quadTo(546f, 627f, 537f, 636f)
                lineTo(477f, 696f)
                lineTo(599f, 696f)
                quadTo(641f, 696f, 668.5f, 668.5f)
                quadTo(696f, 641f, 696f, 599f)
                lineTo(696f, 477f)
                lineTo(636f, 537f)
                quadTo(627f, 546f, 615f, 546f)
                quadTo(603f, 546f, 594f, 537f)
                quadTo(585f, 528f, 585f, 515.5f)
                quadTo(585f, 503f, 594f, 494f)
                lineTo(705f, 382f)
                quadTo(714f, 373f, 726f, 373f)
                quadTo(738f, 373f, 747f, 382f)
                lineTo(859f, 494f)
                quadTo(868f, 503f, 868f, 515f)
                quadTo(868f, 527f, 859f, 536f)
                quadTo(850f, 545f, 837.5f, 545f)
                quadTo(825f, 545f, 816f, 536f)
                lineTo(756f, 477f)
                lineTo(756f, 599f)
                quadTo(756f, 665f, 710f, 710.5f)
                quadTo(664f, 756f, 599f, 756f)
                lineTo(477f, 756f)
                close()
            }
        }.build()
        return _PivotTableChart!!
    }

@Suppress("ObjectPropertyName")
private var _PivotTableChart: ImageVector? = null
