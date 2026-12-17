package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ScienceOff: ImageVector
    get() {
        if (_ScienceOff != null) {
            return _ScienceOff!!
        }
        _ScienceOff = ImageVector.Builder(
            name = "ScienceOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(588f, 504f)
                lineTo(528f, 444f)
                lineTo(528f, 180f)
                lineTo(432f, 180f)
                lineTo(432f, 348f)
                lineTo(372f, 288f)
                lineTo(372f, 180f)
                lineTo(320f, 180f)
                quadTo(307.25f, 180f, 298.63f, 171.32f)
                quadTo(290f, 162.65f, 290f, 149.82f)
                quadTo(290f, 137f, 298.63f, 128.5f)
                quadTo(307.25f, 120f, 320f, 120f)
                lineTo(640f, 120f)
                quadTo(652.75f, 120f, 661.38f, 128.68f)
                quadTo(670f, 137.35f, 670f, 150.18f)
                quadTo(670f, 163f, 661.38f, 171.5f)
                quadTo(652.75f, 180f, 640f, 180f)
                lineTo(588f, 180f)
                lineTo(588f, 504f)
                close()
                moveTo(160f, 780f)
                lineTo(695f, 780f)
                lineTo(411f, 496f)
                lineTo(160f, 780f)
                close()
                moveTo(818f, 903f)
                lineTo(755f, 840f)
                lineTo(172f, 840f)
                quadTo(130.22f, 840f, 112.61f, 801f)
                quadTo(95f, 762f, 124f, 730f)
                lineTo(369f, 454f)
                lineTo(69f, 154f)
                lineTo(111f, 112f)
                lineTo(860f, 861f)
                lineTo(818f, 903f)
                close()
                moveTo(411f, 496f)
                close()
                moveTo(480f, 396f)
                close()
            }
        }.build()
        return _ScienceOff!!
    }

@Suppress("ObjectPropertyName")
private var _ScienceOff: ImageVector? = null
