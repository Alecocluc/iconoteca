package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NestWakeOnPress: ImageVector
    get() {
        if (_NestWakeOnPress != null) {
            return _NestWakeOnPress!!
        }
        _NestWakeOnPress = ImageVector.Builder(
            name = "NestWakeOnPress",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(830f, 519f)
                quadTo(810f, 519f, 795f, 504f)
                quadTo(780f, 489f, 780f, 469f)
                lineTo(780f, 210f)
                quadTo(780f, 189f, 795f, 174.5f)
                quadTo(810f, 160f, 830f, 160f)
                quadTo(851f, 160f, 865.5f, 174.5f)
                quadTo(880f, 189f, 880f, 210f)
                lineTo(880f, 469f)
                quadTo(880f, 489f, 865.5f, 504f)
                quadTo(851f, 519f, 830f, 519f)
                close()
                moveTo(320f, 840f)
                quadTo(303f, 840f, 288f, 833.5f)
                quadTo(273f, 827f, 262f, 816f)
                lineTo(100f, 644f)
                quadTo(92f, 635f, 92f, 623f)
                quadTo(92f, 611f, 100f, 602f)
                lineTo(112f, 590f)
                quadTo(123f, 579f, 137f, 576.5f)
                quadTo(151f, 574f, 166f, 577f)
                lineTo(280f, 602f)
                lineTo(280f, 180f)
                quadTo(280f, 154f, 297f, 137f)
                quadTo(314f, 120f, 340f, 120f)
                quadTo(366f, 120f, 383f, 137f)
                quadTo(400f, 154f, 400f, 180f)
                lineTo(400f, 420f)
                lineTo(436f, 420f)
                quadTo(447f, 420f, 455f, 421.5f)
                quadTo(463f, 423f, 472f, 428f)
                lineTo(635f, 510f)
                quadTo(659f, 522f, 671f, 545f)
                quadTo(683f, 568f, 679f, 594f)
                lineTo(653f, 774f)
                quadTo(648f, 803f, 625f, 821.5f)
                quadTo(602f, 840f, 573f, 840f)
                lineTo(320f, 840f)
                close()
            }
        }.build()
        return _NestWakeOnPress!!
    }

@Suppress("ObjectPropertyName")
private var _NestWakeOnPress: ImageVector? = null
