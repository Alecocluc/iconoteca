package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OnHubDevice: ImageVector
    get() {
        if (_OnHubDevice != null) {
            return _OnHubDevice!!
        }
        _OnHubDevice = ImageVector.Builder(
            name = "OnHubDevice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(351f, 840f)
                quadTo(338f, 840f, 329.5f, 831.5f)
                quadTo(321f, 823f, 321f, 810f)
                quadTo(321f, 797f, 329.5f, 788.5f)
                quadTo(338f, 780f, 351f, 780f)
                lineTo(609f, 780f)
                quadTo(622f, 780f, 630.5f, 788.5f)
                quadTo(639f, 797f, 639f, 810f)
                quadTo(639f, 823f, 630.5f, 831.5f)
                quadTo(622f, 840f, 609f, 840f)
                lineTo(351f, 840f)
                close()
                moveTo(319f, 722f)
                lineTo(279f, 164f)
                quadTo(277f, 144f, 289f, 132f)
                quadTo(301f, 120f, 321f, 120f)
                lineTo(639f, 120f)
                quadTo(659f, 120f, 671f, 132f)
                quadTo(683f, 144f, 681f, 164f)
                lineTo(641f, 722f)
                quadTo(640f, 734f, 631.5f, 742f)
                quadTo(623f, 750f, 611f, 750f)
                lineTo(349f, 750f)
                quadTo(337f, 750f, 328.5f, 742f)
                quadTo(320f, 734f, 319f, 722f)
                close()
            }
        }.build()
        return _OnHubDevice!!
    }

@Suppress("ObjectPropertyName")
private var _OnHubDevice: ImageVector? = null
