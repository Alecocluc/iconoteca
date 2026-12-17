package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ImportantDevices: ImageVector
    get() {
        if (_ImportantDevices != null) {
            return _ImportantDevices!!
        }
        _ImportantDevices = ImageVector.Builder(
            name = "ImportantDevices",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(680f, 840f)
                quadTo(663f, 840f, 651.5f, 828.5f)
                quadTo(640f, 817f, 640f, 800f)
                lineTo(640f, 466f)
                quadTo(640f, 449f, 651.5f, 437.5f)
                quadTo(663f, 426f, 680f, 426f)
                lineTo(840f, 426f)
                quadTo(857f, 426f, 868.5f, 437.5f)
                quadTo(880f, 449f, 880f, 466f)
                lineTo(880f, 800f)
                quadTo(880f, 817f, 868.5f, 828.5f)
                quadTo(857f, 840f, 840f, 840f)
                lineTo(680f, 840f)
                close()
                moveTo(680f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 486f)
                lineTo(680f, 486f)
                lineTo(680f, 780f)
                close()
                moveTo(320f, 840f)
                lineTo(320f, 780f)
                lineTo(410f, 780f)
                lineTo(410f, 680f)
                lineTo(140f, 680f)
                quadTo(115.25f, 680f, 97.63f, 662.37f)
                quadTo(80f, 644.75f, 80f, 620f)
                lineTo(80f, 180f)
                quadTo(80f, 155.25f, 97.63f, 137.62f)
                quadTo(115.25f, 120f, 140f, 120f)
                lineTo(739f, 120f)
                quadTo(765f, 120f, 782.5f, 137.62f)
                quadTo(800f, 155.25f, 800f, 180f)
                lineTo(800f, 366f)
                lineTo(740f, 366f)
                lineTo(740f, 180f)
                lineTo(740.5f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 620f)
                lineTo(580f, 620f)
                lineTo(580f, 680f)
                lineTo(470f, 680f)
                lineTo(470f, 780f)
                lineTo(560f, 780f)
                lineTo(560f, 840f)
                lineTo(320f, 840f)
                close()
                moveTo(355f, 541f)
                lineTo(440f, 476f)
                lineTo(525f, 541f)
                lineTo(494f, 435f)
                lineTo(580f, 366f)
                lineTo(473f, 366f)
                lineTo(440f, 262f)
                lineTo(407f, 366f)
                lineTo(300f, 366f)
                lineTo(386f, 435f)
                lineTo(355f, 541f)
                close()
                moveTo(441f, 400f)
                close()
            }
        }.build()
        return _ImportantDevices!!
    }

@Suppress("ObjectPropertyName")
private var _ImportantDevices: ImageVector? = null
