package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlightTakeoff: ImageVector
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
                moveTo(822f, 459f)
                lineTo(230f, 618f)
                quadTo(210f, 623f, 192f, 615.5f)
                quadTo(174f, 608f, 163f, 591f)
                lineTo(66f, 430f)
                quadTo(58f, 416f, 64f, 400.5f)
                quadTo(70f, 385f, 86f, 380f)
                lineTo(105f, 375f)
                quadTo(113f, 373f, 121.5f, 374.5f)
                quadTo(130f, 376f, 136f, 381f)
                lineTo(239f, 468f)
                lineTo(404f, 423f)
                lineTo(227f, 187f)
                quadTo(214f, 170f, 221f, 148.5f)
                quadTo(228f, 127f, 249f, 122f)
                lineTo(267f, 117f)
                quadTo(277f, 115f, 286.5f, 117f)
                quadTo(296f, 119f, 304f, 126f)
                lineTo(598f, 372f)
                lineTo(782f, 322f)
                quadTo(811f, 315f, 835.5f, 330f)
                quadTo(860f, 345f, 868f, 374f)
                quadTo(876f, 402f, 862.5f, 426.5f)
                quadTo(849f, 451f, 822f, 459f)
                close()
                moveTo(150f, 840f)
                quadTo(137f, 840f, 128.5f, 831.5f)
                quadTo(120f, 823f, 120f, 810f)
                quadTo(120f, 797f, 128.5f, 788.5f)
                quadTo(137f, 780f, 150f, 780f)
                lineTo(810f, 780f)
                quadTo(823f, 780f, 831.5f, 788.5f)
                quadTo(840f, 797f, 840f, 810f)
                quadTo(840f, 823f, 831.5f, 831.5f)
                quadTo(823f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
            }
        }.build()
        return _FlightTakeoff!!
    }

@Suppress("ObjectPropertyName")
private var _FlightTakeoff: ImageVector? = null
