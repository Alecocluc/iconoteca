package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardOptionKey: ImageVector
    get() {
        if (_KeyboardOptionKey != null) {
            return _KeyboardOptionKey!!
        }
        _KeyboardOptionKey = ImageVector.Builder(
            name = "KeyboardOptionKey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(632f, 760f)
                quadTo(615.31f, 760f, 601.66f, 751.5f)
                quadTo(588f, 743f, 580f, 729f)
                lineTo(320f, 260f)
                lineTo(150f, 260f)
                quadTo(137.25f, 260f, 128.63f, 251.32f)
                quadTo(120f, 242.65f, 120f, 229.82f)
                quadTo(120f, 217f, 128.63f, 208.5f)
                quadTo(137.25f, 200f, 150f, 200f)
                lineTo(319f, 200f)
                quadTo(335.69f, 200f, 349.34f, 208.5f)
                quadTo(363f, 217f, 371f, 231f)
                lineTo(631f, 700f)
                lineTo(810f, 700f)
                quadTo(822.75f, 700f, 831.38f, 708.68f)
                quadTo(840f, 717.35f, 840f, 730.18f)
                quadTo(840f, 743f, 831.38f, 751.5f)
                quadTo(822.75f, 760f, 810f, 760f)
                lineTo(632f, 760f)
                close()
                moveTo(640f, 260f)
                quadTo(627.25f, 260f, 618.63f, 251.32f)
                quadTo(610f, 242.65f, 610f, 229.82f)
                quadTo(610f, 217f, 618.63f, 208.5f)
                quadTo(627.25f, 200f, 640f, 200f)
                lineTo(810f, 200f)
                quadTo(822.75f, 200f, 831.38f, 208.68f)
                quadTo(840f, 217.35f, 840f, 230.18f)
                quadTo(840f, 243f, 831.38f, 251.5f)
                quadTo(822.75f, 260f, 810f, 260f)
                lineTo(640f, 260f)
                close()
            }
        }.build()
        return _KeyboardOptionKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOptionKey: ImageVector? = null
