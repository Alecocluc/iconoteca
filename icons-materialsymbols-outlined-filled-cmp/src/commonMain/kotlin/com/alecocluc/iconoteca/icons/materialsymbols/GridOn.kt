package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GridOn: ImageVector
    get() {
        if (_GridOn != null) {
            return _GridOn!!
        }
        _GridOn = ImageVector.Builder(
            name = "GridOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                lineTo(320f, 840f)
                lineTo(320f, 640f)
                lineTo(120f, 640f)
                lineTo(120f, 780f)
                quadTo(120f, 804.75f, 137.63f, 822.37f)
                quadTo(155.25f, 840f, 180f, 840f)
                close()
                moveTo(380f, 840f)
                lineTo(580f, 840f)
                lineTo(580f, 640f)
                lineTo(380f, 640f)
                lineTo(380f, 840f)
                close()
                moveTo(640f, 840f)
                lineTo(780f, 840f)
                quadTo(804.75f, 840f, 822.38f, 822.37f)
                quadTo(840f, 804.75f, 840f, 780f)
                lineTo(840f, 640f)
                lineTo(640f, 640f)
                lineTo(640f, 840f)
                close()
                moveTo(120f, 580f)
                lineTo(320f, 580f)
                lineTo(320f, 380f)
                lineTo(120f, 380f)
                lineTo(120f, 580f)
                close()
                moveTo(380f, 580f)
                lineTo(580f, 580f)
                lineTo(580f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 580f)
                close()
                moveTo(640f, 580f)
                lineTo(840f, 580f)
                lineTo(840f, 380f)
                lineTo(640f, 380f)
                lineTo(640f, 580f)
                close()
                moveTo(120f, 320f)
                lineTo(320f, 320f)
                lineTo(320f, 120f)
                lineTo(180f, 120f)
                quadTo(155.25f, 120f, 137.63f, 137.62f)
                quadTo(120f, 155.25f, 120f, 180f)
                lineTo(120f, 320f)
                close()
                moveTo(380f, 320f)
                lineTo(580f, 320f)
                lineTo(580f, 120f)
                lineTo(380f, 120f)
                lineTo(380f, 320f)
                close()
                moveTo(640f, 320f)
                lineTo(840f, 320f)
                lineTo(840f, 180f)
                quadTo(840f, 155.25f, 822.38f, 137.62f)
                quadTo(804.75f, 120f, 780f, 120f)
                lineTo(640f, 120f)
                lineTo(640f, 320f)
                close()
            }
        }.build()
        return _GridOn!!
    }

@Suppress("ObjectPropertyName")
private var _GridOn: ImageVector? = null
