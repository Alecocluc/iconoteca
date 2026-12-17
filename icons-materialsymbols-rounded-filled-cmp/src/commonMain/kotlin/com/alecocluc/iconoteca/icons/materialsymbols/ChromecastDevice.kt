package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChromecastDevice: ImageVector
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
                moveTo(840f, 570f)
                quadTo(827.25f, 570f, 818.63f, 561.37f)
                quadTo(810f, 552.75f, 810f, 540f)
                lineTo(810f, 420f)
                quadTo(810f, 407.25f, 818.63f, 398.62f)
                quadTo(827.25f, 390f, 840f, 390f)
                lineTo(890f, 390f)
                quadTo(902.75f, 390f, 911.38f, 398.62f)
                quadTo(920f, 407.25f, 920f, 420f)
                lineTo(920f, 540f)
                quadTo(920f, 552.75f, 911.38f, 561.37f)
                quadTo(902.75f, 570f, 890f, 570f)
                lineTo(840f, 570f)
                close()
                moveTo(710f, 640f)
                lineTo(440f, 640f)
                quadTo(424f, 640f, 407.5f, 644.5f)
                quadTo(391f, 649f, 366f, 660f)
                quadTo(327f, 677f, 299f, 683.5f)
                quadTo(271f, 690f, 240f, 690f)
                quadTo(162f, 690f, 101f, 644f)
                quadTo(40f, 598f, 40f, 540f)
                lineTo(40f, 420f)
                quadTo(40f, 361f, 101f, 315.5f)
                quadTo(162f, 270f, 240f, 270f)
                quadTo(271f, 270f, 299f, 276.5f)
                quadTo(327f, 283f, 366f, 300f)
                quadTo(391f, 311f, 407.5f, 315.5f)
                quadTo(424f, 320f, 440f, 320f)
                lineTo(710f, 320f)
                quadTo(734.75f, 320f, 752.38f, 337.62f)
                quadTo(770f, 355.25f, 770f, 380f)
                lineTo(770f, 580f)
                quadTo(770f, 604.75f, 752.38f, 622.37f)
                quadTo(734.75f, 640f, 710f, 640f)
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
