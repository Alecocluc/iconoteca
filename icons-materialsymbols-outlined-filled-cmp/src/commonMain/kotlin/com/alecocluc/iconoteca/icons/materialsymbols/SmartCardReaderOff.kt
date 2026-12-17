package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SmartCardReaderOff: ImageVector
    get() {
        if (_SmartCardReaderOff != null) {
            return _SmartCardReaderOff!!
        }
        _SmartCardReaderOff = ImageVector.Builder(
            name = "SmartCardReaderOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 869f)
                lineTo(794f, 830f)
                lineTo(80f, 830f)
                lineTo(80f, 710f)
                quadTo(80f, 685f, 97.5f, 667.5f)
                quadTo(115f, 650f, 140f, 650f)
                lineTo(614f, 650f)
                lineTo(534f, 570f)
                lineTo(203f, 570f)
                lineTo(203f, 239f)
                lineTo(26f, 62f)
                lineTo(69f, 19f)
                lineTo(876f, 826f)
                lineTo(833f, 869f)
                close()
                moveTo(263f, 30f)
                lineTo(697f, 30f)
                quadTo(721f, 30f, 739f, 48f)
                quadTo(757f, 66f, 757f, 90f)
                lineTo(757f, 570f)
                lineTo(705f, 570f)
                lineTo(554f, 419f)
                quadTo(583f, 419f, 604f, 398f)
                quadTo(625f, 377f, 625f, 348f)
                quadTo(625f, 319f, 604f, 298f)
                quadTo(583f, 277f, 554f, 277f)
                quadTo(525f, 277f, 504f, 298f)
                quadTo(483f, 319f, 483f, 348f)
                lineTo(206f, 71f)
                quadTo(212f, 54f, 227.5f, 42f)
                quadTo(243f, 30f, 263f, 30f)
                close()
                moveTo(323f, 501f)
                lineTo(346f, 501f)
                quadTo(369f, 501f, 386f, 488f)
                quadTo(403f, 475f, 415f, 451f)
                lineTo(323f, 359f)
                lineTo(323f, 501f)
                close()
            }
        }.build()
        return _SmartCardReaderOff!!
    }

@Suppress("ObjectPropertyName")
private var _SmartCardReaderOff: ImageVector? = null
