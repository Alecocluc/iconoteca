package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Male: ImageVector
    get() {
        if (_Male != null) {
            return _Male!!
        }
        _Male = ImageVector.Builder(
            name = "Male",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 190f)
                lineTo(800f, 350f)
                quadTo(800f, 363f, 791.5f, 371.5f)
                quadTo(783f, 380f, 770f, 380f)
                quadTo(757f, 380f, 748.5f, 371.5f)
                quadTo(740f, 363f, 740f, 350f)
                lineTo(740f, 263f)
                lineTo(556f, 446f)
                quadTo(577f, 475f, 588.5f, 509.5f)
                quadTo(600f, 544f, 600f, 580f)
                quadTo(600f, 672f, 536f, 736f)
                quadTo(472f, 800f, 380f, 800f)
                quadTo(288f, 800f, 224f, 736f)
                quadTo(160f, 672f, 160f, 580f)
                quadTo(160f, 488f, 224f, 424f)
                quadTo(288f, 360f, 380f, 360f)
                quadTo(416f, 360f, 450f, 371.5f)
                quadTo(484f, 383f, 513f, 404f)
                lineTo(697f, 220f)
                lineTo(610f, 220f)
                quadTo(597f, 220f, 588.5f, 211.5f)
                quadTo(580f, 203f, 580f, 190f)
                quadTo(580f, 177f, 588.5f, 168.5f)
                quadTo(597f, 160f, 610f, 160f)
                lineTo(770f, 160f)
                quadTo(783f, 160f, 791.5f, 168.5f)
                quadTo(800f, 177f, 800f, 190f)
                close()
                moveTo(267f, 467f)
                quadTo(220f, 514f, 220f, 580f)
                quadTo(220f, 646f, 267f, 693f)
                quadTo(314f, 740f, 380f, 740f)
                quadTo(446f, 740f, 493f, 693f)
                quadTo(540f, 646f, 540f, 580f)
                quadTo(540f, 514f, 493f, 467f)
                quadTo(446f, 420f, 380f, 420f)
                quadTo(314f, 420f, 267f, 467f)
                close()
            }
        }.build()
        return _Male!!
    }

@Suppress("ObjectPropertyName")
private var _Male: ImageVector? = null
