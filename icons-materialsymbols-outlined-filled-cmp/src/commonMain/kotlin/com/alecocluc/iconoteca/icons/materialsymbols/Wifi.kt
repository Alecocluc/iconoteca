package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Wifi: ImageVector
    get() {
        if (_Wifi != null) {
            return _Wifi!!
        }
        _Wifi = ImageVector.Builder(
            name = "Wifi",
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
                moveTo(63f, 434f)
                lineTo(0f, 371f)
                quadTo(93f, 276f, 216.5f, 218f)
                quadTo(340f, 160f, 480f, 160f)
                quadTo(620f, 160f, 743.5f, 218f)
                quadTo(867f, 276f, 960f, 371f)
                lineTo(897f, 434f)
                quadTo(809f, 350f, 704.5f, 300f)
                quadTo(600f, 250f, 480f, 250f)
                quadTo(360f, 250f, 255.5f, 300f)
                quadTo(151f, 350f, 63f, 434f)
                close()
            }
        }.build()
        return _Wifi!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi: ImageVector? = null
