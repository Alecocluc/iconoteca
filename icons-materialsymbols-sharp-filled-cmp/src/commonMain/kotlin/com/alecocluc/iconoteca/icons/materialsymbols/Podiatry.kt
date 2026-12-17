package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Podiatry: ImageVector
    get() {
        if (_Podiatry != null) {
            return _Podiatry!!
        }
        _Podiatry = ImageVector.Builder(
            name = "Podiatry",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(671f, 599f)
                lineTo(878f, 392f)
                lineTo(920f, 434f)
                lineTo(713f, 641f)
                lineTo(671f, 599f)
                close()
                moveTo(30f, 790f)
                lineTo(30f, 624f)
                quadTo(69f, 614f, 105f, 597f)
                quadTo(141f, 580f, 172f, 554f)
                lineTo(227f, 615f)
                lineTo(249f, 593f)
                lineTo(198f, 535f)
                quadTo(208f, 527f, 217f, 517.5f)
                quadTo(226f, 508f, 235f, 497f)
                lineTo(288f, 554f)
                lineTo(310f, 532f)
                lineTo(255f, 473f)
                lineTo(271f, 451f)
                quadTo(279f, 440f, 284f, 426f)
                lineTo(347f, 495f)
                lineTo(370f, 472f)
                lineTo(297f, 397f)
                lineTo(359f, 287f)
                lineTo(566f, 80f)
                lineTo(850f, 364f)
                lineTo(424f, 790f)
                lineTo(30f, 790f)
                close()
            }
        }.build()
        return _Podiatry!!
    }

@Suppress("ObjectPropertyName")
private var _Podiatry: ImageVector? = null
