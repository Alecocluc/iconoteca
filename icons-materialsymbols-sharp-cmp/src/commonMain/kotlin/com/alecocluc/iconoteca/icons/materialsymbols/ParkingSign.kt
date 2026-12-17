package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ParkingSign: ImageVector
    get() {
        if (_ParkingSign != null) {
            return _ParkingSign!!
        }
        _ParkingSign = ImageVector.Builder(
            name = "ParkingSign",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 430f)
                lineTo(655f, 430f)
                lineTo(655f, 350f)
                lineTo(800f, 350f)
                lineTo(800f, 190f)
                lineTo(600f, 190f)
                lineTo(600f, 430f)
                close()
                moveTo(655f, 300f)
                lineTo(655f, 240f)
                lineTo(745f, 240f)
                lineTo(745f, 300f)
                lineTo(655f, 300f)
                close()
                moveTo(460f, 540f)
                lineTo(460f, 80f)
                lineTo(920f, 80f)
                lineTo(920f, 540f)
                lineTo(720f, 540f)
                lineTo(720f, 840f)
                lineTo(660f, 840f)
                lineTo(660f, 540f)
                lineTo(460f, 540f)
                close()
                moveTo(520f, 480f)
                lineTo(860f, 480f)
                lineTo(860f, 140f)
                lineTo(520f, 140f)
                lineTo(520f, 480f)
                close()
                moveTo(320f, 840f)
                lineTo(320f, 756f)
                lineTo(80f, 756f)
                lineTo(80f, 696f)
                lineTo(340f, 696f)
                lineTo(340f, 486f)
                lineTo(80f, 486f)
                lineTo(80f, 426f)
                lineTo(317f, 426f)
                lineTo(262f, 260f)
                lineTo(80f, 260f)
                lineTo(80f, 200f)
                lineTo(305f, 200f)
                lineTo(400f, 486f)
                lineTo(400f, 840f)
                lineTo(320f, 840f)
                close()
                moveTo(235f, 646f)
                quadTo(258.33f, 646f, 274.67f, 630.25f)
                quadTo(291f, 614.5f, 291f, 592f)
                quadTo(291f, 568.67f, 274.74f, 552.33f)
                quadTo(258.47f, 536f, 235.24f, 536f)
                quadTo(212f, 536f, 196.5f, 552.26f)
                quadTo(181f, 568.53f, 181f, 591.76f)
                quadTo(181f, 615f, 196.75f, 630.5f)
                quadTo(212.5f, 646f, 235f, 646f)
                close()
                moveTo(690f, 310f)
                close()
            }
        }.build()
        return _ParkingSign!!
    }

@Suppress("ObjectPropertyName")
private var _ParkingSign: ImageVector? = null
