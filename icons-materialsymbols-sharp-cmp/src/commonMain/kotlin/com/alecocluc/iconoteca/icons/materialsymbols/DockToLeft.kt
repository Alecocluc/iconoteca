package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DockToLeft: ImageVector
    get() {
        if (_DockToLeft != null) {
            return _DockToLeft!!
        }
        _DockToLeft = ImageVector.Builder(
            name = "DockToLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(633f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(633f, 180f)
                lineTo(633f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(573f, 780f)
                lineTo(573f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(633f, 780f)
                lineTo(780f, 780f)
                lineTo(633f, 780f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _DockToLeft!!
    }

@Suppress("ObjectPropertyName")
private var _DockToLeft: ImageVector? = null
