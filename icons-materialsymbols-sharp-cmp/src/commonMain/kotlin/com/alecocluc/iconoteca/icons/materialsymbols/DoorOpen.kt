package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DoorOpen: ImageVector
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
                moveTo(440f, 510f)
                quadTo(453f, 510f, 461.5f, 501f)
                quadTo(470f, 492f, 470f, 480f)
                quadTo(470f, 467f, 461.5f, 458.5f)
                quadTo(453f, 450f, 440f, 450f)
                quadTo(428f, 450f, 419f, 458.5f)
                quadTo(410f, 467f, 410f, 480f)
                quadTo(410f, 492f, 419f, 501f)
                quadTo(428f, 510f, 440f, 510f)
                close()
                moveTo(260f, 840f)
                lineTo(260f, 780f)
                lineTo(540f, 731f)
                lineTo(540f, 232f)
                lineTo(260f, 189f)
                lineTo(260f, 130f)
                lineTo(600f, 189f)
                lineTo(600f, 780f)
                lineTo(260f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(200f, 780f)
                lineTo(200f, 130f)
                lineTo(760f, 130f)
                lineTo(760f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(260f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 190f)
                lineTo(260f, 190f)
                lineTo(260f, 780f)
                close()
            }
        }.build()
        return _DoorOpen!!
    }

@Suppress("ObjectPropertyName")
private var _DoorOpen: ImageVector? = null
