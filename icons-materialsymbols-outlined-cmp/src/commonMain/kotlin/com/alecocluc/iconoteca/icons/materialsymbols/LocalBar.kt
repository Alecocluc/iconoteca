package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocalBar: ImageVector
    get() {
        if (_LocalBar != null) {
            return _LocalBar!!
        }
        _LocalBar = ImageVector.Builder(
            name = "LocalBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 840f)
                lineTo(240f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 536f)
                lineTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(510f, 536f)
                lineTo(510f, 780f)
                lineTo(720f, 780f)
                lineTo(720f, 840f)
                lineTo(240f, 840f)
                close()
                moveTo(281f, 265f)
                lineTo(679f, 265f)
                lineTo(762f, 184f)
                lineTo(198f, 184f)
                lineTo(281f, 265f)
                close()
                moveTo(480f, 481f)
                lineTo(624f, 325f)
                lineTo(336f, 325f)
                lineTo(480f, 481f)
                close()
                moveTo(480f, 481f)
                close()
            }
        }.build()
        return _LocalBar!!
    }

@Suppress("ObjectPropertyName")
private var _LocalBar: ImageVector? = null
