package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ParkingValet: ImageVector
    get() {
        if (_ParkingValet != null) {
            return _ParkingValet!!
        }
        _ParkingValet = ImageVector.Builder(
            name = "ParkingValet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(625f, 840f)
                lineTo(605f, 600f)
                lineTo(545f, 560f)
                lineTo(545f, 400f)
                quadTo(545f, 367f, 568.5f, 343.5f)
                quadTo(592f, 320f, 625f, 320f)
                lineTo(640f, 320f)
                lineTo(680f, 400f)
                lineTo(720f, 320f)
                lineTo(735f, 320f)
                quadTo(768f, 320f, 791.5f, 343.5f)
                quadTo(815f, 367f, 815f, 400f)
                lineTo(815f, 560f)
                lineTo(755f, 600f)
                lineTo(735f, 840f)
                lineTo(625f, 840f)
                close()
                moveTo(680f, 280f)
                quadTo(651f, 280f, 628f, 256.5f)
                quadTo(605f, 233f, 605f, 200f)
                lineTo(755f, 200f)
                quadTo(755f, 233f, 734f, 256.5f)
                quadTo(713f, 280f, 680f, 280f)
                close()
                moveTo(605f, 170f)
                lineTo(605f, 120f)
                quadTo(605f, 103f, 616.5f, 91.5f)
                quadTo(628f, 80f, 645f, 80f)
                lineTo(715f, 80f)
                quadTo(732f, 80f, 743.5f, 91.5f)
                quadTo(755f, 103f, 755f, 120f)
                lineTo(755f, 170f)
                lineTo(605f, 170f)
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
        return _ParkingValet!!
    }

@Suppress("ObjectPropertyName")
private var _ParkingValet: ImageVector? = null
