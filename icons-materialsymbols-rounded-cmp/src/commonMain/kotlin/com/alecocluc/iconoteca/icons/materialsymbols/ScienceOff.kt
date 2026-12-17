package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ScienceOff: ImageVector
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
                quadTo(307f, 180f, 298.5f, 171.5f)
                quadTo(290f, 163f, 290f, 150f)
                quadTo(290f, 137f, 298.5f, 128.5f)
                quadTo(307f, 120f, 320f, 120f)
                lineTo(640f, 120f)
                quadTo(653f, 120f, 661.5f, 128.5f)
                quadTo(670f, 137f, 670f, 150f)
                quadTo(670f, 163f, 661.5f, 171.5f)
                quadTo(653f, 180f, 640f, 180f)
                lineTo(588f, 180f)
                lineTo(588f, 504f)
                close()
                moveTo(160f, 780f)
                lineTo(695f, 780f)
                lineTo(411f, 496f)
                lineTo(160f, 780f)
                close()
                moveTo(797f, 882f)
                lineTo(755f, 840f)
                lineTo(172f, 840f)
                quadTo(130f, 840f, 112.5f, 801f)
                quadTo(95f, 762f, 124f, 730f)
                lineTo(369f, 454f)
                lineTo(90f, 175f)
                quadTo(81f, 166f, 81f, 154f)
                quadTo(81f, 142f, 90f, 133f)
                quadTo(99f, 124f, 111f, 124f)
                quadTo(123f, 124f, 132f, 133f)
                lineTo(839f, 840f)
                quadTo(848f, 849f, 848f, 861f)
                quadTo(848f, 873f, 839f, 882f)
                quadTo(830f, 891f, 818f, 891f)
                quadTo(806f, 891f, 797f, 882f)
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
