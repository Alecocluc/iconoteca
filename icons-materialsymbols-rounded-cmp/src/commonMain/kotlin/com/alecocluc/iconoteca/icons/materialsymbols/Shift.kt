package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Shift: ImageVector
    get() {
        if (_Shift != null) {
            return _Shift!!
        }
        _Shift = ImageVector.Builder(
            name = "Shift",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 810f)
                lineTo(320f, 530f)
                lineTo(182f, 530f)
                quadTo(162.64f, 530f, 154.82f, 513f)
                quadTo(147f, 496f, 159f, 481f)
                lineTo(457f, 110f)
                quadTo(465.88f, 99f, 479.94f, 99f)
                quadTo(494f, 99f, 503f, 110f)
                lineTo(801f, 481f)
                quadTo(813f, 496f, 805.18f, 513f)
                quadTo(797.36f, 530f, 778f, 530f)
                lineTo(640f, 530f)
                lineTo(640f, 810f)
                quadTo(640f, 822.75f, 631.38f, 831.37f)
                quadTo(622.75f, 840f, 610f, 840f)
                lineTo(350f, 840f)
                quadTo(337.25f, 840f, 328.63f, 831.37f)
                quadTo(320f, 822.75f, 320f, 810f)
                close()
                moveTo(380f, 780f)
                lineTo(580f, 780f)
                lineTo(580f, 470f)
                lineTo(713f, 470f)
                lineTo(480f, 174f)
                lineTo(247f, 470f)
                lineTo(380f, 470f)
                lineTo(380f, 780f)
                close()
                moveTo(480f, 470f)
                close()
            }
        }.build()
        return _Shift!!
    }

@Suppress("ObjectPropertyName")
private var _Shift: ImageVector? = null
