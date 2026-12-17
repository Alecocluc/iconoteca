package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WindowSensor: ImageVector
    get() {
        if (_WindowSensor != null) {
            return _WindowSensor!!
        }
        _WindowSensor = ImageVector.Builder(
            name = "WindowSensor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(858.5f, 341.37f)
                quadTo(850f, 332.75f, 850f, 320f)
                lineTo(850f, 160f)
                quadTo(850f, 147.25f, 858.68f, 138.62f)
                quadTo(867.35f, 130f, 880.18f, 130f)
                quadTo(893f, 130f, 901.5f, 138.62f)
                quadTo(910f, 147.25f, 910f, 160f)
                lineTo(910f, 320f)
                quadTo(910f, 332.75f, 901.32f, 341.37f)
                quadTo(892.65f, 350f, 879.82f, 350f)
                quadTo(867f, 350f, 858.5f, 341.37f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(760f, 120f)
                lineTo(760f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(210f, 450f)
                lineTo(400f, 450f)
                lineTo(400f, 410f)
                lineTo(480f, 410f)
                lineTo(480f, 450f)
                lineTo(670f, 450f)
                lineTo(670f, 210f)
                lineTo(210f, 210f)
                lineTo(210f, 450f)
                close()
                moveTo(210f, 750f)
                lineTo(670f, 750f)
                lineTo(670f, 510f)
                lineTo(210f, 510f)
                lineTo(210f, 750f)
                close()
                moveTo(180f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _WindowSensor!!
    }

@Suppress("ObjectPropertyName")
private var _WindowSensor: ImageVector? = null
