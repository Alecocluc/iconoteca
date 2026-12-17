package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BikeDock: ImageVector
    get() {
        if (_BikeDock != null) {
            return _BikeDock!!
        }
        _BikeDock = ImageVector.Builder(
            name = "BikeDock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 840f)
                quadTo(136f, 840f, 128f, 830.5f)
                quadTo(120f, 821f, 120f, 808f)
                quadTo(120f, 795f, 128.5f, 785.5f)
                quadTo(137f, 776f, 150f, 773f)
                lineTo(317f, 730f)
                lineTo(374f, 174f)
                quadTo(376f, 151f, 393.5f, 135.5f)
                quadTo(411f, 120f, 434f, 120f)
                lineTo(525f, 120f)
                quadTo(548f, 120f, 565.5f, 135.5f)
                quadTo(583f, 151f, 585f, 174f)
                lineTo(643f, 730f)
                lineTo(808f, 772f)
                quadTo(822f, 776f, 831f, 785f)
                quadTo(840f, 794f, 840f, 808f)
                quadTo(840f, 821f, 831.5f, 830.5f)
                quadTo(823f, 840f, 810f, 840f)
                lineTo(148f, 840f)
                close()
                moveTo(440f, 740f)
                lineTo(520f, 740f)
                lineTo(520f, 220f)
                quadTo(520f, 203f, 508.5f, 191.5f)
                quadTo(497f, 180f, 480f, 180f)
                quadTo(463f, 180f, 451.5f, 191.5f)
                quadTo(440f, 203f, 440f, 220f)
                lineTo(440f, 740f)
                close()
            }
        }.build()
        return _BikeDock!!
    }

@Suppress("ObjectPropertyName")
private var _BikeDock: ImageVector? = null
