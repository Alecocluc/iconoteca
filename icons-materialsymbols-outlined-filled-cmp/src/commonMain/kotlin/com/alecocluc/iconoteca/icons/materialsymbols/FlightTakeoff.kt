package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlightTakeoff: ImageVector
    get() {
        if (_FlightTakeoff != null) {
            return _FlightTakeoff!!
        }
        _FlightTakeoff = ImageVector.Builder(
            name = "FlightTakeoff",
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
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(186f, 630f)
                lineTo(43f, 392f)
                lineTo(122f, 370f)
                lineTo(239f, 468f)
                lineTo(404f, 423f)
                lineTo(190f, 138f)
                lineTo(288f, 112f)
                lineTo(598f, 372f)
                lineTo(782f, 322f)
                quadTo(811f, 315f, 835.5f, 330f)
                quadTo(860f, 345f, 868f, 374f)
                quadTo(876f, 402f, 862.5f, 426.5f)
                quadTo(849f, 451f, 822f, 459f)
                lineTo(186f, 630f)
                close()
            }
        }.build()
        return _FlightTakeoff!!
    }

@Suppress("ObjectPropertyName")
private var _FlightTakeoff: ImageVector? = null
