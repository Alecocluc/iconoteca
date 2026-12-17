package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoneyOff: ImageVector
    get() {
        if (_MoneyOff != null) {
            return _MoneyOff!!
        }
        _MoneyOff = ImageVector.Builder(
            name = "MoneyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(577f, 337f)
                quadTo(563f, 303f, 537f, 284f)
                quadTo(511f, 265f, 475f, 265f)
                quadTo(444f, 265f, 420f, 275.5f)
                quadTo(396f, 286f, 379f, 306f)
                lineTo(337f, 264f)
                quadTo(358f, 240f, 385.5f, 226f)
                quadTo(413f, 212f, 444f, 208f)
                lineTo(444f, 120f)
                lineTo(504f, 120f)
                lineTo(504f, 207f)
                quadTo(546f, 212f, 580.5f, 237.5f)
                quadTo(615f, 263f, 635f, 311f)
                lineTo(577f, 337f)
                close()
                moveTo(806f, 904f)
                lineTo(614f, 712f)
                quadTo(592f, 733f, 563.5f, 743f)
                quadTo(535f, 753f, 504f, 755f)
                lineTo(504f, 840f)
                lineTo(444f, 840f)
                lineTo(444f, 754f)
                quadTo(387f, 746f, 349f, 708.5f)
                quadTo(311f, 671f, 295f, 617f)
                lineTo(355f, 596f)
                quadTo(369f, 647f, 400.5f, 672f)
                quadTo(432f, 697f, 480f, 697f)
                quadTo(506f, 697f, 530.5f, 690.5f)
                quadTo(555f, 684f, 570f, 668f)
                lineTo(57f, 155f)
                lineTo(100f, 112f)
                lineTo(849f, 861f)
                lineTo(806f, 904f)
                close()
            }
        }.build()
        return _MoneyOff!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyOff: ImageVector? = null
