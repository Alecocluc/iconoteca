package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Wifi2Bar: ImageVector
    get() {
        if (_Wifi2Bar != null) {
            return _Wifi2Bar!!
        }
        _Wifi2Bar = ImageVector.Builder(
            name = "Wifi2Bar",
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
                moveTo(232f, 603f)
                lineTo(169f, 540f)
                quadTo(239f, 470f, 315.5f, 435f)
                quadTo(392f, 400f, 480f, 400f)
                quadTo(568f, 400f, 644.5f, 435f)
                quadTo(721f, 470f, 791f, 540f)
                lineTo(728f, 603f)
                quadTo(667f, 542f, 605f, 516f)
                quadTo(543f, 490f, 480f, 490f)
                quadTo(417f, 490f, 355f, 516f)
                quadTo(293f, 542f, 232f, 603f)
                close()
            }
        }.build()
        return _Wifi2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi2Bar: ImageVector? = null
