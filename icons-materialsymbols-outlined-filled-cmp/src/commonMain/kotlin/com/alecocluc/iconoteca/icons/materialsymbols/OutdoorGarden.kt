package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OutdoorGarden: ImageVector
    get() {
        if (_OutdoorGarden != null) {
            return _OutdoorGarden!!
        }
        _OutdoorGarden = ImageVector.Builder(
            name = "OutdoorGarden",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81f, 840f)
                lineTo(327f, 840f)
                lineTo(327f, 240f)
                lineTo(204f, 120f)
                lineTo(81f, 240f)
                lineTo(81f, 840f)
                close()
                moveTo(357f, 840f)
                lineTo(603f, 840f)
                lineTo(603f, 240f)
                lineTo(480f, 120f)
                lineTo(357f, 240f)
                lineTo(357f, 840f)
                close()
                moveTo(633f, 840f)
                lineTo(879f, 840f)
                lineTo(879f, 240f)
                lineTo(756f, 120f)
                lineTo(633f, 240f)
                lineTo(633f, 840f)
                close()
            }
        }.build()
        return _OutdoorGarden!!
    }

@Suppress("ObjectPropertyName")
private var _OutdoorGarden: ImageVector? = null
