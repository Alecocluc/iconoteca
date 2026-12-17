package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Cable: ImageVector
    get() {
        if (_Cable != null) {
            return _Cable!!
        }
        _Cable = ImageVector.Builder(
            name = "Cable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 840f)
                quadTo(177f, 840f, 168.5f, 831.5f)
                quadTo(160f, 823f, 160f, 810f)
                lineTo(160f, 760f)
                lineTo(150f, 760f)
                quadTo(137f, 760f, 128.5f, 751.5f)
                quadTo(120f, 743f, 120f, 730f)
                lineTo(120f, 610f)
                quadTo(120f, 597f, 128.5f, 588.5f)
                quadTo(137f, 580f, 150f, 580f)
                lineTo(200f, 580f)
                lineTo(200f, 270f)
                quadTo(200f, 206f, 247f, 163f)
                quadTo(294f, 120f, 360f, 120f)
                quadTo(423f, 120f, 466.5f, 163.5f)
                quadTo(510f, 207f, 510f, 270f)
                lineTo(510f, 690f)
                quadTo(510f, 728f, 536f, 754f)
                quadTo(562f, 780f, 600f, 780f)
                quadTo(641f, 780f, 670.5f, 754.5f)
                quadTo(700f, 729f, 700f, 690f)
                lineTo(700f, 380f)
                lineTo(650f, 380f)
                quadTo(637f, 380f, 628.5f, 371.5f)
                quadTo(620f, 363f, 620f, 350f)
                lineTo(620f, 230f)
                quadTo(620f, 217f, 628.5f, 208.5f)
                quadTo(637f, 200f, 650f, 200f)
                lineTo(660f, 200f)
                lineTo(660f, 150f)
                quadTo(660f, 137f, 668.5f, 128.5f)
                quadTo(677f, 120f, 690f, 120f)
                lineTo(770f, 120f)
                quadTo(783f, 120f, 791.5f, 128.5f)
                quadTo(800f, 137f, 800f, 150f)
                lineTo(800f, 200f)
                lineTo(810f, 200f)
                quadTo(823f, 200f, 831.5f, 208.5f)
                quadTo(840f, 217f, 840f, 230f)
                lineTo(840f, 350f)
                quadTo(840f, 363f, 831.5f, 371.5f)
                quadTo(823f, 380f, 810f, 380f)
                lineTo(760f, 380f)
                lineTo(760f, 690f)
                quadTo(760f, 754f, 713f, 797f)
                quadTo(666f, 840f, 600f, 840f)
                quadTo(537f, 840f, 493.5f, 796.5f)
                quadTo(450f, 753f, 450f, 690f)
                lineTo(450f, 270f)
                quadTo(450f, 232f, 424f, 206f)
                quadTo(398f, 180f, 360f, 180f)
                quadTo(319f, 180f, 289.5f, 205.5f)
                quadTo(260f, 231f, 260f, 270f)
                lineTo(260f, 580f)
                lineTo(310f, 580f)
                quadTo(323f, 580f, 331.5f, 588.5f)
                quadTo(340f, 597f, 340f, 610f)
                lineTo(340f, 730f)
                quadTo(340f, 743f, 331.5f, 751.5f)
                quadTo(323f, 760f, 310f, 760f)
                lineTo(300f, 760f)
                lineTo(300f, 810f)
                quadTo(300f, 823f, 291.5f, 831.5f)
                quadTo(283f, 840f, 270f, 840f)
                lineTo(190f, 840f)
                close()
            }
        }.build()
        return _Cable!!
    }

@Suppress("ObjectPropertyName")
private var _Cable: ImageVector? = null
