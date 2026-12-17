package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChromecastDevice: ImageVector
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
                moveTo(770f, 640f)
                lineTo(440.48f, 640f)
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
                lineTo(770f, 320f)
                lineTo(770f, 640f)
                close()
                moveTo(240f, 630f)
                quadTo(264.06f, 630f, 287.03f, 624.5f)
                quadTo(310f, 619f, 342f, 605f)
                quadTo(375f, 591f, 396.97f, 585.5f)
                quadTo(418.94f, 580f, 440f, 580f)
                lineTo(710f, 580f)
                lineTo(710f, 380f)
                lineTo(440f, 380f)
                quadTo(418.94f, 380f, 396.97f, 374.5f)
                quadTo(375f, 369f, 342f, 355f)
                quadTo(310f, 341f, 287.03f, 335.5f)
                quadTo(264.06f, 330f, 240f, 330f)
                quadTo(186f, 330f, 143f, 357.64f)
                quadTo(100f, 385.29f, 100f, 420f)
                lineTo(100f, 465f)
                lineTo(115f, 465f)
                quadTo(121f, 465f, 125.5f, 469.5f)
                quadTo(130f, 474f, 130f, 480f)
                quadTo(130f, 486f, 125.5f, 490.5f)
                quadTo(121f, 495f, 115f, 495f)
                lineTo(100f, 495f)
                lineTo(100f, 540f)
                quadTo(100f, 574.71f, 143f, 602.36f)
                quadTo(186f, 630f, 240f, 630f)
                close()
                moveTo(100f, 480f)
                close()
            }
        }.build()
        return _ChromecastDevice!!
    }

@Suppress("ObjectPropertyName")
private var _ChromecastDevice: ImageVector? = null
