package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SsidChart: ImageVector
    get() {
        if (_SsidChart != null) {
            return _SsidChart!!
        }
        _SsidChart = ImageVector.Builder(
            name = "SsidChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 840f)
                lineTo(233f, 600f)
                lineTo(120f, 681f)
                lineTo(120f, 607f)
                lineTo(239f, 522f)
                lineTo(484f, 760f)
                lineTo(656f, 623f)
                lineTo(840f, 623f)
                lineTo(840f, 683f)
                lineTo(676f, 683f)
                lineTo(481f, 840f)
                close()
                moveTo(481f, 454f)
                lineTo(306f, 279f)
                lineTo(120f, 414f)
                lineTo(120f, 340f)
                lineTo(312f, 200f)
                lineTo(487f, 375f)
                lineTo(840f, 120f)
                lineTo(840f, 194f)
                lineTo(481f, 454f)
                close()
            }
        }.build()
        return _SsidChart!!
    }

@Suppress("ObjectPropertyName")
private var _SsidChart: ImageVector? = null
