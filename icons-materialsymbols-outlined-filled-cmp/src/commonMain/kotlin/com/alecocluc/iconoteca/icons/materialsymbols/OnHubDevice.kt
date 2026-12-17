package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OnHubDevice: ImageVector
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
                moveTo(321f, 840f)
                lineTo(321f, 780f)
                lineTo(639f, 780f)
                lineTo(639f, 840f)
                lineTo(321f, 840f)
                close()
                moveTo(321f, 750f)
                lineTo(279f, 164f)
                quadTo(277f, 144f, 289f, 132f)
                quadTo(301f, 120f, 321f, 120f)
                lineTo(639f, 120f)
                quadTo(659f, 120f, 671f, 132f)
                quadTo(683f, 144f, 681f, 164f)
                lineTo(639f, 750f)
                lineTo(321f, 750f)
                close()
            }
        }.build()
        return _OnHubDevice!!
    }

@Suppress("ObjectPropertyName")
private var _OnHubDevice: ImageVector? = null
