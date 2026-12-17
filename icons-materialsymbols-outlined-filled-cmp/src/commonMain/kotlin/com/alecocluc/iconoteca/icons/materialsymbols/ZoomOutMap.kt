package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ZoomOutMap: ImageVector
    get() {
        if (_ZoomOutMap != null) {
            return _ZoomOutMap!!
        }
        _ZoomOutMap = ImageVector.Builder(
            name = "ZoomOutMap",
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
                moveTo(610f, 840f)
                lineTo(610f, 780f)
                lineTo(737f, 780f)
                lineTo(590f, 633f)
                lineTo(633f, 590f)
                lineTo(780f, 737f)
                lineTo(780f, 610f)
                lineTo(840f, 610f)
                lineTo(840f, 840f)
                lineTo(610f, 840f)
                close()
                moveTo(327f, 370f)
                lineTo(180f, 223f)
                lineTo(180f, 350f)
                lineTo(120f, 350f)
                lineTo(120f, 120f)
                lineTo(350f, 120f)
                lineTo(350f, 180f)
                lineTo(223f, 180f)
                lineTo(370f, 327f)
                lineTo(327f, 370f)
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
        return _ZoomOutMap!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOutMap: ImageVector? = null
