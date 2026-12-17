package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Candle: ImageVector
    get() {
        if (_Candle != null) {
            return _Candle!!
        }
        _Candle = ImageVector.Builder(
            name = "Candle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(401.5f, 287.5f)
                quadTo(370f, 255f, 370f, 209f)
                quadTo(370f, 155f, 404.5f, 115f)
                quadTo(439f, 75f, 480f, 40f)
                quadTo(517f, 78f, 553.5f, 117f)
                quadTo(590f, 156f, 590f, 209f)
                quadTo(590f, 255f, 557.5f, 287.5f)
                quadTo(525f, 320f, 479f, 320f)
                quadTo(433f, 320f, 401.5f, 287.5f)
                close()
                moveTo(847.5f, 667.5f)
                quadTo(860f, 655f, 860f, 638f)
                quadTo(860f, 621f, 847.5f, 609f)
                quadTo(835f, 597f, 818f, 597f)
                quadTo(801f, 597f, 788.5f, 609f)
                quadTo(776f, 621f, 776f, 638f)
                quadTo(776f, 655f, 788.5f, 667.5f)
                quadTo(801f, 680f, 818f, 680f)
                quadTo(835f, 680f, 847.5f, 667.5f)
                close()
                moveTo(720f, 880f)
                lineTo(240f, 880f)
                quadTo(190f, 880f, 155f, 845f)
                quadTo(120f, 810f, 120f, 759f)
                lineTo(120f, 680f)
                lineTo(359f, 680f)
                lineTo(359f, 420f)
                quadTo(359f, 395f, 376.5f, 377.5f)
                quadTo(394f, 360f, 419f, 360f)
                lineTo(540f, 360f)
                quadTo(565f, 360f, 582.5f, 377.5f)
                quadTo(600f, 395f, 600f, 420f)
                lineTo(600f, 680f)
                lineTo(725f, 680f)
                quadTo(720f, 670f, 718f, 659.5f)
                quadTo(716f, 649f, 716f, 638f)
                quadTo(716f, 596f, 746f, 566.5f)
                quadTo(776f, 537f, 818f, 537f)
                quadTo(860f, 537f, 890f, 566.5f)
                quadTo(920f, 596f, 920f, 638f)
                quadTo(920f, 675f, 897.5f, 702.5f)
                quadTo(875f, 730f, 840f, 738f)
                lineTo(840f, 760f)
                quadTo(840f, 810f, 805f, 845f)
                quadTo(770f, 880f, 720f, 880f)
                close()
            }
        }.build()
        return _Candle!!
    }

@Suppress("ObjectPropertyName")
private var _Candle: ImageVector? = null
