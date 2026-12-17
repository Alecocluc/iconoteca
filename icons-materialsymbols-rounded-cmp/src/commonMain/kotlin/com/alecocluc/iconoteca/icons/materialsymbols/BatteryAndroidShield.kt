package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BatteryAndroidShield: ImageVector
    get() {
        if (_BatteryAndroidShield != null) {
            return _BatteryAndroidShield!!
        }
        _BatteryAndroidShield = ImageVector.Builder(
            name = "BatteryAndroidShield",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130f, 720f)
                quadTo(92f, 720f, 66f, 694f)
                quadTo(40f, 668f, 40f, 630f)
                lineTo(40f, 330f)
                quadTo(40f, 292f, 66f, 266f)
                quadTo(92f, 240f, 130f, 240f)
                lineTo(496f, 240f)
                quadTo(511f, 240f, 518.5f, 249.5f)
                quadTo(526f, 259f, 526f, 270f)
                quadTo(526f, 281f, 518f, 290.5f)
                quadTo(510f, 300f, 495f, 300f)
                lineTo(130f, 300f)
                quadTo(117f, 300f, 108.5f, 308.5f)
                quadTo(100f, 317f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 643f, 108.5f, 651.5f)
                quadTo(117f, 660f, 130f, 660f)
                lineTo(584f, 660f)
                quadTo(597f, 660f, 605.5f, 668.5f)
                quadTo(614f, 677f, 614f, 690f)
                quadTo(614f, 703f, 605.5f, 711.5f)
                quadTo(597f, 720f, 584f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(100f, 660f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                close()
                moveTo(727.5f, 673.5f)
                quadTo(721f, 672f, 716f, 669f)
                quadTo(651f, 634f, 607.5f, 553.5f)
                quadTo(564f, 473f, 560f, 377f)
                quadTo(560f, 369f, 564.5f, 364.5f)
                quadTo(569f, 360f, 577f, 359f)
                quadTo(606f, 355f, 641f, 339f)
                quadTo(676f, 323f, 722f, 292f)
                quadTo(730f, 287f, 740f, 287f)
                quadTo(750f, 287f, 758f, 292f)
                quadTo(804f, 323f, 839f, 339f)
                quadTo(874f, 355f, 903f, 359f)
                quadTo(910f, 360f, 915f, 365f)
                quadTo(920f, 370f, 920f, 377f)
                quadTo(916f, 473f, 872.5f, 553.5f)
                quadTo(829f, 634f, 764f, 669f)
                quadTo(759f, 672f, 752.5f, 673.5f)
                quadTo(746f, 675f, 740f, 675f)
                quadTo(734f, 675f, 727.5f, 673.5f)
                close()
                moveTo(740f, 614f)
                quadTo(785f, 589f, 816f, 533.5f)
                quadTo(847f, 478f, 857f, 410f)
                quadTo(831f, 402f, 802.5f, 387.5f)
                quadTo(774f, 373f, 740f, 352f)
                lineTo(740f, 614f)
                close()
            }
        }.build()
        return _BatteryAndroidShield!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidShield: ImageVector? = null
