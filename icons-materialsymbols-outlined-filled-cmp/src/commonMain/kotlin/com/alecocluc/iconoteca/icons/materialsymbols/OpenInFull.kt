package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OpenInFull: ImageVector
    get() {
        if (_OpenInFull != null) {
            return _OpenInFull!!
        }
        _OpenInFull = ImageVector.Builder(
            name = "OpenInFull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 540f)
                lineTo(180f, 540f)
                lineTo(180f, 738f)
                lineTo(738f, 180f)
                lineTo(540f, 180f)
                lineTo(540f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 420f)
                lineTo(780f, 420f)
                lineTo(780f, 222f)
                lineTo(222f, 780f)
                lineTo(420f, 780f)
                lineTo(420f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _OpenInFull!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInFull: ImageVector? = null
