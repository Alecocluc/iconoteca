package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ParkingMeter: ImageVector
    get() {
        if (_ParkingMeter != null) {
            return _ParkingMeter!!
        }
        _ParkingMeter = ImageVector.Builder(
            name = "ParkingMeter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(349f, 840f)
                quadTo(336f, 840f, 328f, 831.5f)
                quadTo(320f, 823f, 320f, 810f)
                lineTo(320f, 756f)
                lineTo(80f, 756f)
                lineTo(80f, 426f)
                lineTo(317f, 426f)
                lineTo(262f, 260f)
                lineTo(80f, 260f)
                lineTo(80f, 200f)
                lineTo(272f, 200f)
                quadTo(287f, 200f, 298.5f, 208f)
                quadTo(310f, 216f, 315f, 230f)
                lineTo(400f, 486f)
                lineTo(400f, 810f)
                quadTo(400f, 823f, 391.5f, 831.5f)
                quadTo(383f, 840f, 370f, 840f)
                lineTo(349f, 840f)
                close()
                moveTo(235f, 646f)
                quadTo(258f, 646f, 274.5f, 630.5f)
                quadTo(291f, 615f, 291f, 592f)
                quadTo(291f, 569f, 274.5f, 552.5f)
                quadTo(258f, 536f, 235f, 536f)
                quadTo(212f, 536f, 196.5f, 552.5f)
                quadTo(181f, 569f, 181f, 592f)
                quadTo(181f, 615f, 196.5f, 630.5f)
                quadTo(212f, 646f, 235f, 646f)
                close()
                moveTo(611f, 279f)
                lineTo(651f, 279f)
                quadTo(654f, 266f, 665f, 257.5f)
                quadTo(676f, 249f, 690f, 249f)
                quadTo(704f, 249f, 715f, 257.5f)
                quadTo(726f, 266f, 729f, 279f)
                lineTo(769f, 279f)
                quadTo(764f, 250f, 742f, 229.5f)
                quadTo(720f, 209f, 690f, 209f)
                quadTo(660f, 209f, 638f, 229.5f)
                quadTo(616f, 250f, 611f, 279f)
                close()
                moveTo(620f, 399f)
                lineTo(760f, 399f)
                lineTo(760f, 359f)
                lineTo(620f, 359f)
                lineTo(620f, 399f)
                close()
                moveTo(660f, 840f)
                lineTo(660f, 539f)
                lineTo(538f, 539f)
                lineTo(488f, 338f)
                quadTo(485f, 325f, 483f, 312f)
                quadTo(481f, 299f, 481f, 287f)
                quadTo(481f, 202f, 541f, 140.5f)
                quadTo(601f, 79f, 690f, 79f)
                quadTo(779f, 79f, 839f, 140.5f)
                quadTo(899f, 202f, 899f, 287f)
                quadTo(899f, 299f, 897f, 312f)
                quadTo(895f, 325f, 892f, 338f)
                lineTo(842f, 539f)
                lineTo(720f, 539f)
                lineTo(720f, 840f)
                lineTo(660f, 840f)
                close()
            }
        }.build()
        return _ParkingMeter!!
    }

@Suppress("ObjectPropertyName")
private var _ParkingMeter: ImageVector? = null
