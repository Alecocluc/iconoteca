package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DoorOpen: ImageVector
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
                moveTo(461.5f, 501.32f)
                quadTo(470f, 492.65f, 470f, 479.82f)
                quadTo(470f, 467f, 461.32f, 458.5f)
                quadTo(452.65f, 450f, 439.82f, 450f)
                quadTo(427f, 450f, 418.5f, 458.68f)
                quadTo(410f, 467.35f, 410f, 480.18f)
                quadTo(410f, 493f, 418.68f, 501.5f)
                quadTo(427.35f, 510f, 440.18f, 510f)
                quadTo(453f, 510f, 461.5f, 501.32f)
                close()
                moveTo(260f, 840f)
                lineTo(260f, 780f)
                lineTo(540f, 731f)
                lineTo(540f, 265f)
                quadTo(540f, 251f, 532.5f, 240.5f)
                quadTo(525f, 230f, 512f, 228f)
                lineTo(260f, 189f)
                lineTo(260f, 130f)
                lineTo(526f, 176f)
                quadTo(558f, 181f, 579f, 205.9f)
                quadTo(600f, 230.8f, 600f, 264f)
                lineTo(600f, 730f)
                quadTo(600f, 751.66f, 585.82f, 768.46f)
                quadTo(571.64f, 785.27f, 550f, 789f)
                lineTo(260f, 840f)
                close()
                moveTo(260f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 190f)
                lineTo(260f, 190f)
                lineTo(260f, 189f)
                lineTo(260f, 780f)
                close()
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
            }
        }.build()
        return _DoorOpen!!
    }

@Suppress("ObjectPropertyName")
private var _DoorOpen: ImageVector? = null
