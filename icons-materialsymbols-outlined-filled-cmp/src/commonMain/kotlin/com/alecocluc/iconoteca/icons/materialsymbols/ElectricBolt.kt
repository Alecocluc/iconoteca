package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ElectricBolt: ImageVector
    get() {
        if (_ElectricBolt != null) {
            return _ElectricBolt!!
        }
        _ElectricBolt = ImageVector.Builder(
            name = "ElectricBolt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(286f, 881f)
                lineTo(457f, 574f)
                lineTo(120f, 534f)
                lineTo(615f, 79f)
                lineTo(674f, 79f)
                lineTo(503f, 386f)
                lineTo(840f, 426f)
                lineTo(345f, 881f)
                lineTo(286f, 881f)
                close()
            }
        }.build()
        return _ElectricBolt!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricBolt: ImageVector? = null
