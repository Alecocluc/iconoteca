package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.JamboardKiosk: ImageVector
    get() {
        if (_JamboardKiosk != null) {
            return _JamboardKiosk!!
        }
        _JamboardKiosk = ImageVector.Builder(
            name = "JamboardKiosk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 840f)
                lineTo(250f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 640f)
                lineTo(80f, 640f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 640f)
                lineTo(510f, 640f)
                lineTo(510f, 780f)
                lineTo(710f, 780f)
                lineTo(710f, 840f)
                lineTo(250f, 840f)
                close()
                moveTo(140f, 580f)
                lineTo(820f, 580f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 580f)
                close()
                moveTo(140f, 580f)
                lineTo(140f, 180f)
                lineTo(140f, 580f)
                close()
            }
        }.build()
        return _JamboardKiosk!!
    }

@Suppress("ObjectPropertyName")
private var _JamboardKiosk: ImageVector? = null
