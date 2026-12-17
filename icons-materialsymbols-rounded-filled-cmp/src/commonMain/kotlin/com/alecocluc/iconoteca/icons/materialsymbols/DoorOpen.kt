package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DoorOpen: ImageVector
    get() {
        if (_DoorOpen != null) {
            return _DoorOpen!!
        }
        _DoorOpen = ImageVector.Builder(
            name = "DoorOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.32f)
                quadTo(120f, 822.65f, 120f, 809.82f)
                quadTo(120f, 797f, 128.63f, 788.5f)
                quadTo(137.25f, 780f, 150f, 780f)
                lineTo(200f, 780f)
                lineTo(200f, 190f)
                quadTo(200f, 165.25f, 217.63f, 147.62f)
                quadTo(235.25f, 130f, 260f, 130f)
                lineTo(700f, 130f)
                quadTo(724.75f, 130f, 742.38f, 147.62f)
                quadTo(760f, 165.25f, 760f, 190f)
                lineTo(760f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(700f, 780f)
                lineTo(700f, 190f)
                lineTo(526f, 190f)
                lineTo(526f, 176f)
                quadTo(558f, 181f, 579f, 206.5f)
                quadTo(600f, 232f, 600f, 264f)
                lineTo(600f, 730f)
                quadTo(600f, 751.66f, 585.82f, 768.46f)
                quadTo(571.64f, 785.27f, 550f, 789f)
                lineTo(550f, 780f)
                lineTo(700f, 780f)
                close()
                moveTo(440.5f, 510f)
                quadTo(453f, 510f, 461.5f, 501f)
                quadTo(470f, 492f, 470f, 479.5f)
                quadTo(470f, 467f, 461.38f, 458.5f)
                quadTo(452.75f, 450f, 440f, 450f)
                quadTo(428f, 450f, 419f, 458.62f)
                quadTo(410f, 467.25f, 410f, 480f)
                quadTo(410f, 492f, 419f, 501f)
                quadTo(428f, 510f, 440.5f, 510f)
                close()
            }
        }.build()
        return _DoorOpen!!
    }

@Suppress("ObjectPropertyName")
private var _DoorOpen: ImageVector? = null
