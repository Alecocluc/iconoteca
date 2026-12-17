package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DoorOpen: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(200f, 780f)
                lineTo(200f, 190f)
                quadTo(200f, 165.25f, 217.63f, 147.62f)
                quadTo(235.25f, 130f, 260f, 130f)
                lineTo(700f, 130f)
                quadTo(724.75f, 130f, 742.38f, 147.62f)
                quadTo(760f, 165.25f, 760f, 190f)
                lineTo(760f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(600f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 190f)
                lineTo(526f, 190f)
                lineTo(526f, 176f)
                quadTo(558f, 181f, 579f, 205.9f)
                quadTo(600f, 230.8f, 600f, 264f)
                lineTo(600f, 780f)
                close()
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
            }
        }.build()
        return _DoorOpen!!
    }

@Suppress("ObjectPropertyName")
private var _DoorOpen: ImageVector? = null
