package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Asterisk: ImageVector
    get() {
        if (_Asterisk != null) {
            return _Asterisk!!
        }
        _Asterisk = ImageVector.Builder(
            name = "Asterisk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 840f)
                lineTo(450f, 552f)
                lineTo(247f, 755f)
                lineTo(205f, 713f)
                lineTo(408f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(409f, 450f)
                lineTo(205f, 246f)
                lineTo(247f, 204f)
                lineTo(450f, 407f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 408f)
                lineTo(714f, 204f)
                lineTo(756f, 246f)
                lineTo(552f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(553f, 510f)
                lineTo(756f, 713f)
                lineTo(714f, 755f)
                lineTo(510f, 551f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null
