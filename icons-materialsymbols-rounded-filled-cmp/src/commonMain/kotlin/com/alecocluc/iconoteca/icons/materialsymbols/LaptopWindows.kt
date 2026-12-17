package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LaptopWindows: ImageVector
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
                quadTo(17f, 800f, 8.5f, 791.5f)
                quadTo(0f, 783f, 0f, 770f)
                quadTo(0f, 757f, 8.5f, 748.5f)
                quadTo(17f, 740f, 30f, 740f)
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
                quadTo(943f, 740f, 951.5f, 748.5f)
                quadTo(960f, 757f, 960f, 770f)
                quadTo(960f, 783f, 951.5f, 791.5f)
                quadTo(943f, 800f, 930f, 800f)
                lineTo(30f, 800f)
                close()
            }
        }.build()
        return _LaptopWindows!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopWindows: ImageVector? = null
