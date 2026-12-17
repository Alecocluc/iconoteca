package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ElectricBolt: ImageVector
    get() {
        if (_ElectricBolt != null) {
            return _ElectricBolt!!
        }
        _ElectricBolt = ImageVector.Builder(
            name = "ElectricBolt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2f)
                lineTo(2.5f, 13f)
                lineTo(13f, 14f)
                lineToRelative(-5f, 7f)
                lineToRelative(1f, 1f)
                lineToRelative(12.5f, -11f)
                lineTo(11f, 10f)
                lineToRelative(5f, -7f)
                close()
            }
        }.build()
        return _ElectricBolt!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricBolt: ImageVector? = null
