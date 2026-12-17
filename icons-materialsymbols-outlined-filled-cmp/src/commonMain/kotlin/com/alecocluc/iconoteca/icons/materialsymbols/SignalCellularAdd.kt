package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalCellularAdd: ImageVector
    get() {
        if (_SignalCellularAdd != null) {
            return _SignalCellularAdd!!
        }
        _SignalCellularAdd = ImageVector.Builder(
            name = "SignalCellularAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 880f)
                lineTo(740f, 760f)
                lineTo(620f, 760f)
                lineTo(620f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 580f)
                lineTo(800f, 580f)
                lineTo(800f, 700f)
                lineTo(920f, 700f)
                lineTo(920f, 760f)
                lineTo(800f, 760f)
                lineTo(800f, 880f)
                lineTo(740f, 880f)
                close()
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 548f)
                quadTo(855f, 533f, 826.82f, 525f)
                quadTo(798.64f, 517f, 770f, 517f)
                quadTo(681.32f, 517f, 619.16f, 579.16f)
                quadTo(557f, 641.32f, 557f, 730f)
                quadTo(557f, 772f, 573f, 811f)
                quadTo(589f, 850f, 619f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _SignalCellularAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAdd: ImageVector? = null
