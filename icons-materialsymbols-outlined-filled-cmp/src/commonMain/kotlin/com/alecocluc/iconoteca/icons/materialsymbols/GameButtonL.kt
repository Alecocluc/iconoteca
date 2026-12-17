package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GameButtonL: ImageVector
    get() {
        if (_GameButtonL != null) {
            return _GameButtonL!!
        }
        _GameButtonL = ImageVector.Builder(
            name = "GameButtonL",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 314f)
                quadTo(80f, 250f, 124.5f, 205f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205f)
                quadTo(880f, 250f, 880f, 314f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(424f, 621f)
                lineTo(597f, 621f)
                lineTo(597f, 575f)
                lineTo(474f, 575f)
                lineTo(474f, 340f)
                lineTo(424f, 340f)
                lineTo(424f, 621f)
                close()
            }
        }.build()
        return _GameButtonL!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonL: ImageVector? = null
