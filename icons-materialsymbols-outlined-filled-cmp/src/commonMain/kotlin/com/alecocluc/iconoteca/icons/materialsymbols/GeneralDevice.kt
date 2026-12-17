package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GeneralDevice: ImageVector
    get() {
        if (_GeneralDevice != null) {
            return _GeneralDevice!!
        }
        _GeneralDevice = ImageVector.Builder(
            name = "GeneralDevice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 750f)
                lineTo(320f, 180f)
                quadTo(320f, 155f, 337.5f, 137.5f)
                quadTo(355f, 120f, 380f, 120f)
                lineTo(580f, 120f)
                quadTo(605f, 120f, 622.5f, 137.5f)
                quadTo(640f, 155f, 640f, 180f)
                lineTo(640f, 750f)
                lineTo(320f, 750f)
                close()
                moveTo(320f, 840f)
                lineTo(320f, 780f)
                lineTo(640f, 780f)
                lineTo(640f, 840f)
                lineTo(320f, 840f)
                close()
            }
        }.build()
        return _GeneralDevice!!
    }

@Suppress("ObjectPropertyName")
private var _GeneralDevice: ImageVector? = null
