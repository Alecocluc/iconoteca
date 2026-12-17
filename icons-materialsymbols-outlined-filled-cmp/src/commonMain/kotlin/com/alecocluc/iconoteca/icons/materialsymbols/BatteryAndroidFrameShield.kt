package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BatteryAndroidFrameShield: ImageVector
    get() {
        if (_BatteryAndroidFrameShield != null) {
            return _BatteryAndroidFrameShield!!
        }
        _BatteryAndroidFrameShield = ImageVector.Builder(
            name = "BatteryAndroidFrameShield",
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
                lineTo(689f, 240f)
                lineTo(500f, 300f)
                lineTo(130f, 300f)
                quadTo(117f, 300f, 108.5f, 308.5f)
                quadTo(100f, 317f, 100f, 330f)
                lineTo(100f, 630f)
                quadTo(100f, 643f, 108.5f, 651.5f)
                quadTo(117f, 660f, 130f, 660f)
                lineTo(614f, 660f)
                quadTo(630f, 677f, 648f, 692.5f)
                quadTo(666f, 708f, 687f, 720f)
                lineTo(130f, 720f)
                close()
                moveTo(740f, 680f)
                quadTo(663f, 652f, 611.5f, 560.5f)
                quadTo(560f, 469f, 560f, 360f)
                quadTo(594f, 360f, 637f, 341f)
                quadTo(680f, 322f, 740f, 280f)
                quadTo(800f, 322f, 843f, 341f)
                quadTo(886f, 360f, 920f, 360f)
                quadTo(920f, 469f, 868.5f, 560.5f)
                quadTo(817f, 652f, 740f, 680f)
                close()
                moveTo(740f, 614f)
                quadTo(785f, 589f, 816f, 533.5f)
                quadTo(847f, 478f, 857f, 410f)
                quadTo(831f, 402f, 802.5f, 387.5f)
                quadTo(774f, 373f, 740f, 352f)
                lineTo(740f, 614f)
                close()
                moveTo(590f, 630f)
                lineTo(130f, 630f)
                lineTo(130f, 330f)
                lineTo(501f, 330f)
                quadTo(504f, 413f, 525f, 491f)
                quadTo(546f, 569f, 590f, 630f)
                close()
            }
        }.build()
        return _BatteryAndroidFrameShield!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameShield: ImageVector? = null
