package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GridOff: ImageVector
    get() {
        if (_GridOff != null) {
            return _GridOff!!
        }
        _GridOff = ImageVector.Builder(
            name = "GridOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(754f, 840f)
                lineTo(640f, 840f)
                lineTo(640f, 726f)
                lineTo(580f, 666f)
                lineTo(580f, 840f)
                lineTo(380f, 840f)
                lineTo(380f, 640f)
                lineTo(554f, 640f)
                lineTo(494f, 580f)
                lineTo(380f, 580f)
                lineTo(380f, 466f)
                lineTo(320f, 406f)
                lineTo(320f, 580f)
                lineTo(120f, 580f)
                lineTo(120f, 380f)
                lineTo(294f, 380f)
                lineTo(234f, 320f)
                lineTo(120f, 320f)
                lineTo(120f, 206f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 640f)
                lineTo(320f, 640f)
                lineTo(320f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(840f, 754f)
                lineTo(726f, 640f)
                lineTo(840f, 640f)
                lineTo(840f, 754f)
                close()
                moveTo(666f, 580f)
                lineTo(640f, 554f)
                lineTo(640f, 380f)
                lineTo(840f, 380f)
                lineTo(840f, 580f)
                lineTo(666f, 580f)
                close()
                moveTo(580f, 494f)
                lineTo(466f, 380f)
                lineTo(580f, 380f)
                lineTo(580f, 494f)
                close()
                moveTo(406f, 320f)
                lineTo(380f, 294f)
                lineTo(380f, 120f)
                lineTo(580f, 120f)
                lineTo(580f, 320f)
                lineTo(406f, 320f)
                close()
                moveTo(640f, 320f)
                lineTo(640f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 320f)
                lineTo(640f, 320f)
                close()
                moveTo(320f, 234f)
                lineTo(206f, 120f)
                lineTo(320f, 120f)
                lineTo(320f, 234f)
                close()
            }
        }.build()
        return _GridOff!!
    }

@Suppress("ObjectPropertyName")
private var _GridOff: ImageVector? = null
