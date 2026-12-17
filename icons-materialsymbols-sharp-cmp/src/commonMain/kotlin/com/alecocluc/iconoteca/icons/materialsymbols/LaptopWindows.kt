package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LaptopWindows: ImageVector
    get() {
        if (_LaptopWindows != null) {
            return _LaptopWindows!!
        }
        _LaptopWindows = ImageVector.Builder(
            name = "LaptopWindows",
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
                lineTo(141f, 740f)
                lineTo(141f, 698f)
                lineTo(81f, 698f)
                lineTo(81f, 120f)
                lineTo(879f, 120f)
                lineTo(879f, 698f)
                lineTo(819f, 698f)
                lineTo(819f, 740f)
                lineTo(960f, 740f)
                lineTo(960f, 800f)
                lineTo(0f, 800f)
                close()
                moveTo(141f, 638f)
                lineTo(819f, 638f)
                lineTo(819f, 180f)
                lineTo(141f, 180f)
                lineTo(141f, 638f)
                close()
                moveTo(141f, 638f)
                lineTo(141f, 180f)
                lineTo(141f, 638f)
                close()
            }
        }.build()
        return _LaptopWindows!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopWindows: ImageVector? = null
