package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SmartCardReaderOff: ImageVector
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
                moveTo(697f, 30f)
                quadTo(721f, 30f, 739f, 48f)
                quadTo(757f, 66f, 757f, 90f)
                lineTo(757f, 570f)
                lineTo(705f, 570f)
                lineTo(697f, 562f)
                lineTo(697f, 90f)
                lineTo(225f, 90f)
                lineTo(206f, 71f)
                quadTo(212f, 54f, 227.5f, 42f)
                quadTo(243f, 30f, 262.55f, 30f)
                lineTo(697f, 30f)
                close()
                moveTo(554f, 419f)
                lineTo(483f, 348f)
                quadTo(483f, 319f, 504f, 298f)
                quadTo(525f, 277f, 554f, 277f)
                quadTo(583.29f, 277f, 604.14f, 297.86f)
                quadTo(625f, 318.71f, 625f, 348f)
                quadTo(625f, 377f, 604f, 398f)
                quadTo(583f, 419f, 554f, 419f)
                close()
                moveTo(323f, 501f)
                lineTo(323f, 273f)
                lineTo(433f, 383f)
                quadTo(426.59f, 437.24f, 403.69f, 469.12f)
                quadTo(380.8f, 501f, 346f, 501f)
                lineTo(323f, 501f)
                close()
                moveTo(140f, 770f)
                lineTo(734f, 770f)
                lineTo(674f, 710f)
                lineTo(140f, 710f)
                lineTo(140f, 770f)
                close()
                moveTo(833f, 869f)
                lineTo(794f, 830f)
                lineTo(80f, 830f)
                lineTo(80f, 710f)
                quadTo(80f, 685.25f, 97.63f, 667.62f)
                quadTo(115.25f, 650f, 140f, 650f)
                lineTo(614f, 650f)
                lineTo(263f, 299f)
                lineTo(263f, 570f)
                lineTo(203f, 570f)
                lineTo(203f, 239f)
                lineTo(26f, 62f)
                lineTo(69f, 19f)
                lineTo(876f, 826f)
                lineTo(833f, 869f)
                close()
                moveTo(437f, 770f)
                close()
                moveTo(461f, 326f)
                close()
                moveTo(399f, 434f)
                close()
            }
        }.build()
        return _SmartCardReaderOff!!
    }

@Suppress("ObjectPropertyName")
private var _SmartCardReaderOff: ImageVector? = null
