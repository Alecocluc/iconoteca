package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChromecastDevice: ImageVector
    get() {
        if (_ChromecastDevice != null) {
            return _ChromecastDevice!!
        }
        _ChromecastDevice = ImageVector.Builder(
            name = "ChromecastDevice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(810f, 570f)
                lineTo(810f, 390f)
                lineTo(920f, 390f)
                lineTo(920f, 570f)
                lineTo(810f, 570f)
                close()
                moveTo(240f, 690f)
                quadTo(162f, 690f, 101f, 644f)
                quadTo(40f, 598f, 40f, 540f)
                lineTo(40f, 420f)
                quadTo(40f, 361f, 101f, 315.5f)
                quadTo(162f, 270f, 240f, 270f)
                quadTo(271f, 270f, 299f, 276.5f)
                quadTo(327f, 283f, 366f, 300f)
                quadTo(378f, 306f, 388.5f, 309.5f)
                quadTo(399f, 313f, 407.5f, 315.5f)
                quadTo(416f, 318f, 424f, 319f)
                quadTo(432f, 320f, 440.24f, 320f)
                lineTo(770f, 320f)
                lineTo(770f, 640f)
                lineTo(440.24f, 640f)
                quadTo(432f, 640f, 424f, 641f)
                quadTo(416f, 642f, 407.5f, 644.5f)
                quadTo(399f, 647f, 388.5f, 650.5f)
                quadTo(378f, 654f, 366f, 660f)
                quadTo(327f, 677f, 299f, 683.5f)
                quadTo(271f, 690f, 240f, 690f)
                close()
                moveTo(85f, 495f)
                lineTo(115f, 495f)
                quadTo(121f, 495f, 125.5f, 490.5f)
                quadTo(130f, 486f, 130f, 480f)
                quadTo(130f, 474f, 125.5f, 469.5f)
                quadTo(121f, 465f, 115f, 465f)
                lineTo(85f, 465f)
                quadTo(79f, 465f, 74.5f, 469.5f)
                quadTo(70f, 474f, 70f, 480f)
                quadTo(70f, 486f, 74.5f, 490.5f)
                quadTo(79f, 495f, 85f, 495f)
                close()
            }
        }.build()
        return _ChromecastDevice!!
    }

@Suppress("ObjectPropertyName")
private var _ChromecastDevice: ImageVector? = null
