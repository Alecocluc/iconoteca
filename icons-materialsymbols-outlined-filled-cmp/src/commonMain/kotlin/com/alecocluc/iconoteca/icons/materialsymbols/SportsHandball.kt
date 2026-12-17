package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsHandball: ImageVector
    get() {
        if (_SportsHandball != null) {
            return _SportsHandball!!
        }
        _SportsHandball = ImageVector.Builder(
            name = "SportsHandball",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 954f)
                lineTo(302f, 924f)
                lineTo(430f, 706f)
                lineTo(348f, 657f)
                lineTo(273f, 778f)
                lineTo(223f, 748f)
                lineTo(452f, 377f)
                quadTo(410f, 340f, 389f, 296.5f)
                quadTo(368f, 253f, 368f, 205f)
                quadTo(368f, 167f, 375.5f, 135f)
                quadTo(383f, 103f, 402f, 65f)
                lineTo(454f, 93f)
                quadTo(440f, 122f, 434f, 147.5f)
                quadTo(428f, 173f, 428f, 199f)
                quadTo(428f, 247f, 451f, 286f)
                quadTo(474f, 325f, 528f, 357f)
                lineTo(625f, 414f)
                quadTo(682f, 447f, 709.5f, 495.5f)
                quadTo(737f, 544f, 737f, 607f)
                quadTo(737f, 646f, 725f, 686f)
                quadTo(713f, 726f, 693f, 762f)
                lineTo(641f, 732f)
                quadTo(658f, 700f, 667.5f, 669.5f)
                quadTo(677f, 639f, 677f, 607f)
                quadTo(677f, 569f, 664f, 537.5f)
                quadTo(651f, 506f, 625f, 489f)
                lineTo(352f, 954f)
                close()
                moveTo(637f, 346f)
                quadTo(607f, 346f, 585.5f, 324.5f)
                quadTo(564f, 303f, 564f, 273f)
                quadTo(564f, 243f, 585.5f, 221.5f)
                quadTo(607f, 200f, 637f, 200f)
                quadTo(667f, 200f, 688.5f, 221.5f)
                quadTo(710f, 243f, 710f, 273f)
                quadTo(710f, 303f, 688.5f, 324.5f)
                quadTo(667f, 346f, 637f, 346f)
                close()
                moveTo(543f, 160f)
                quadTo(517f, 160f, 500f, 143f)
                quadTo(483f, 126f, 483f, 100f)
                quadTo(483f, 74f, 500f, 57f)
                quadTo(517f, 40f, 543f, 40f)
                quadTo(569f, 40f, 586f, 57f)
                quadTo(603f, 74f, 603f, 100f)
                quadTo(603f, 126f, 586f, 143f)
                quadTo(569f, 160f, 543f, 160f)
                close()
            }
        }.build()
        return _SportsHandball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsHandball: ImageVector? = null
