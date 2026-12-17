package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RMobiledata: ImageVector
    get() {
        if (_RMobiledata != null) {
            return _RMobiledata!!
        }
        _RMobiledata = ImageVector.Builder(
            name = "RMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 285f)
                lineTo(140f, 370f)
                quadTo(140f, 382.75f, 131.32f, 391.37f)
                quadTo(122.65f, 400f, 109.82f, 400f)
                quadTo(97f, 400f, 88.5f, 391.37f)
                quadTo(80f, 382.75f, 80f, 370f)
                lineTo(80f, 110f)
                quadTo(80f, 97.25f, 88.63f, 88.62f)
                quadTo(97.25f, 80f, 110f, 80f)
                lineTo(301f, 80f)
                quadTo(325f, 80f, 343f, 98f)
                quadTo(361f, 116f, 361f, 140f)
                lineTo(361f, 225f)
                quadTo(361f, 244f, 349f, 261f)
                quadTo(337f, 278f, 304f, 282f)
                lineTo(334f, 350f)
                quadTo(342f, 367.65f, 332f, 383.82f)
                quadTo(322f, 400f, 302f, 400f)
                quadTo(291f, 400f, 282.39f, 394f)
                quadTo(273.78f, 388f, 269f, 378f)
                lineTo(228f, 285f)
                lineTo(140f, 285f)
                close()
                moveTo(140f, 225f)
                lineTo(301f, 225f)
                lineTo(301f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 225f)
                close()
            }
        }.build()
        return _RMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _RMobiledata: ImageVector? = null
