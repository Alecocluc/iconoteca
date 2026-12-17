package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ParkingSign: ImageVector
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
                lineTo(740f, 350f)
                quadTo(765f, 350f, 782.5f, 332.5f)
                quadTo(800f, 315f, 800f, 290f)
                lineTo(800f, 250f)
                quadTo(800f, 225f, 782.5f, 207.5f)
                quadTo(765f, 190f, 740f, 190f)
                lineTo(600f, 190f)
                lineTo(600f, 430f)
                close()
                moveTo(655f, 300f)
                lineTo(655f, 240f)
                lineTo(745f, 240f)
                lineTo(745f, 300f)
                lineTo(655f, 300f)
                close()
                moveTo(520f, 540f)
                quadTo(496f, 540f, 478f, 522f)
                quadTo(460f, 504f, 460f, 480f)
                lineTo(460f, 140f)
                quadTo(460f, 116f, 478f, 98f)
                quadTo(496f, 80f, 520f, 80f)
                lineTo(860f, 80f)
                quadTo(884f, 80f, 902f, 98f)
                quadTo(920f, 116f, 920f, 140f)
                lineTo(920f, 480f)
                quadTo(920f, 504f, 902f, 522f)
                quadTo(884f, 540f, 860f, 540f)
                lineTo(720f, 540f)
                lineTo(720f, 840f)
                lineTo(660f, 840f)
                lineTo(660f, 540f)
                lineTo(520f, 540f)
                close()
                moveTo(520f, 480f)
                lineTo(860f, 480f)
                lineTo(860f, 140f)
                lineTo(520f, 140f)
                lineTo(520f, 480f)
                close()
                moveTo(690f, 310f)
                close()
                moveTo(349f, 840f)
                quadTo(336f, 840f, 328f, 831.37f)
                quadTo(320f, 822.75f, 320f, 810f)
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
                lineTo(272f, 200f)
                quadTo(287f, 200f, 298.5f, 208f)
                quadTo(310f, 216f, 315f, 230f)
                lineTo(400f, 486f)
                lineTo(400f, 810f)
                quadTo(400f, 822.75f, 391.38f, 831.37f)
                quadTo(382.75f, 840f, 370f, 840f)
                lineTo(349f, 840f)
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
            }
        }.build()
        return _ParkingSign!!
    }

@Suppress("ObjectPropertyName")
private var _ParkingSign: ImageVector? = null
