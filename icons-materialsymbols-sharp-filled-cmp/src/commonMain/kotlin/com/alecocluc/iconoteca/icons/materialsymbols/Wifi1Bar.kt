package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Wifi1Bar: ImageVector
    get() {
        if (_Wifi1Bar != null) {
            return _Wifi1Bar!!
        }
        _Wifi1Bar = ImageVector.Builder(
            name = "Wifi1Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 851f)
                lineTo(332f, 702f)
                quadTo(361f, 673f, 399.5f, 656.5f)
                quadTo(438f, 640f, 480f, 640f)
                quadTo(522f, 640f, 560.5f, 656.5f)
                quadTo(599f, 673f, 628f, 702f)
                lineTo(480f, 851f)
                close()
            }
        }.build()
        return _Wifi1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi1Bar: ImageVector? = null
