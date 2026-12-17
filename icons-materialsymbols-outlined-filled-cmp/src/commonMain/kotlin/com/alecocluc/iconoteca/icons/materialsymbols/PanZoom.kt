package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PanZoom: ImageVector
    get() {
        if (_PanZoom != null) {
            return _PanZoom!!
        }
        _PanZoom = ImageVector.Builder(
            name = "PanZoom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 610f)
                lineTo(180f, 610f)
                lineTo(180f, 737f)
                lineTo(328f, 589f)
                lineTo(371f, 632f)
                lineTo(223f, 780f)
                lineTo(350f, 780f)
                lineTo(350f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(633f, 370f)
                lineTo(590f, 327f)
                lineTo(737f, 180f)
                lineTo(610f, 180f)
                lineTo(610f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 350f)
                lineTo(780f, 350f)
                lineTo(780f, 223f)
                lineTo(633f, 370f)
                close()
            }
        }.build()
        return _PanZoom!!
    }

@Suppress("ObjectPropertyName")
private var _PanZoom: ImageVector? = null
