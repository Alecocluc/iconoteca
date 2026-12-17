package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Wifi1Bar: ImageVector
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
                moveTo(417f, 806f)
                quadTo(390f, 779f, 390f, 743f)
                quadTo(390f, 707f, 417f, 680f)
                quadTo(444f, 653f, 480f, 653f)
                quadTo(516f, 653f, 543f, 680f)
                quadTo(570f, 707f, 570f, 743f)
                quadTo(570f, 779f, 543f, 806f)
                quadTo(516f, 833f, 480f, 833f)
                quadTo(444f, 833f, 417f, 806f)
                close()
            }
        }.build()
        return _Wifi1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi1Bar: ImageVector? = null
