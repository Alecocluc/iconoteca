package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LaptopChromebook: ImageVector
    get() {
        if (_LaptopChromebook != null) {
            return _LaptopChromebook!!
        }
        _LaptopChromebook = ImageVector.Builder(
            name = "LaptopChromebook",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 800f)
                lineTo(0f, 740f)
                lineTo(80f, 740f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 740f)
                lineTo(960f, 740f)
                lineTo(960f, 800f)
                lineTo(0f, 800f)
                close()
                moveTo(396f, 740f)
                lineTo(566f, 740f)
                lineTo(566f, 698f)
                lineTo(396f, 698f)
                lineTo(396f, 740f)
                close()
                moveTo(144f, 638f)
                lineTo(824f, 638f)
                lineTo(824f, 180f)
                lineTo(144f, 180f)
                lineTo(144f, 638f)
                close()
                moveTo(484f, 409f)
                close()
            }
        }.build()
        return _LaptopChromebook!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopChromebook: ImageVector? = null
