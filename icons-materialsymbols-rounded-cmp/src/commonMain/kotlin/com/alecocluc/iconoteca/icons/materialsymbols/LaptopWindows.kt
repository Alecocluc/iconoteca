package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LaptopWindows: ImageVector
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
                moveTo(30f, 800f)
                quadTo(17.25f, 800f, 8.63f, 791.32f)
                quadTo(0f, 782.65f, 0f, 769.82f)
                quadTo(0f, 757f, 8.63f, 748.5f)
                quadTo(17.25f, 740f, 30f, 740f)
                lineTo(141f, 740f)
                lineTo(141f, 698f)
                quadTo(117f, 698f, 99f, 680f)
                quadTo(81f, 662f, 81f, 638f)
                lineTo(81f, 180f)
                quadTo(81f, 156f, 99f, 138f)
                quadTo(117f, 120f, 141f, 120f)
                lineTo(819f, 120f)
                quadTo(843f, 120f, 861f, 138f)
                quadTo(879f, 156f, 879f, 180f)
                lineTo(879f, 638f)
                quadTo(879f, 662f, 861f, 680f)
                quadTo(843f, 698f, 819f, 698f)
                lineTo(819f, 740f)
                lineTo(930f, 740f)
                quadTo(942.75f, 740f, 951.38f, 748.68f)
                quadTo(960f, 757.35f, 960f, 770.18f)
                quadTo(960f, 783f, 951.38f, 791.5f)
                quadTo(942.75f, 800f, 930f, 800f)
                lineTo(30f, 800f)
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
