package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Spa: ImageVector
    get() {
        if (_Spa != null) {
            return _Spa!!
        }
        _Spa = ImageVector.Builder(
            name = "Spa",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(491f, 881f)
                quadTo(409f, 872f, 334.5f, 837f)
                quadTo(260f, 802f, 204f, 742f)
                quadTo(148f, 682f, 114.5f, 599.5f)
                quadTo(81f, 517f, 80f, 414f)
                quadTo(176f, 415f, 252f, 445.5f)
                quadTo(328f, 476f, 381f, 534.5f)
                quadTo(434f, 593f, 462.5f, 680f)
                quadTo(491f, 767f, 491f, 881f)
                close()
                moveTo(479f, 573f)
                quadTo(450f, 523f, 420f, 491f)
                quadTo(390f, 459f, 337f, 425f)
                quadTo(341f, 381f, 353.5f, 334.5f)
                quadTo(366f, 288f, 385f, 243f)
                quadTo(404f, 198f, 428f, 156f)
                quadTo(452f, 114f, 479f, 81f)
                quadTo(506f, 114f, 530.5f, 155.5f)
                quadTo(555f, 197f, 574.5f, 243.5f)
                quadTo(594f, 290f, 606.5f, 337.5f)
                quadTo(619f, 385f, 623f, 430f)
                quadTo(579f, 450f, 542f, 489f)
                quadTo(505f, 528f, 479f, 573f)
                close()
                moveTo(551f, 866f)
                quadTo(548f, 802f, 539f, 742f)
                quadTo(530f, 682f, 513f, 638f)
                quadTo(556f, 541f, 656f, 475.5f)
                quadTo(756f, 410f, 880f, 412f)
                quadTo(872f, 592f, 786f, 706.5f)
                quadTo(700f, 821f, 551f, 866f)
                close()
            }
        }.build()
        return _Spa!!
    }

@Suppress("ObjectPropertyName")
private var _Spa: ImageVector? = null
