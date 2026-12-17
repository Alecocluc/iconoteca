package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FireCheck: ImageVector
    get() {
        if (_FireCheck != null) {
            return _FireCheck!!
        }
        _FireCheck = ImageVector.Builder(
            name = "FireCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(662f, 795f)
                lineTo(816f, 641f)
                quadTo(825f, 632f, 837f, 632f)
                quadTo(849f, 632f, 858f, 641f)
                quadTo(867f, 650f, 867f, 662.5f)
                quadTo(867f, 675f, 858f, 684f)
                lineTo(683f, 859f)
                quadTo(674f, 868f, 662f, 868f)
                quadTo(650f, 868f, 641f, 859f)
                lineTo(553f, 771f)
                quadTo(544f, 762f, 544f, 750f)
                quadTo(544f, 738f, 553f, 729f)
                quadTo(562f, 720f, 574.5f, 720f)
                quadTo(587f, 720f, 596f, 729f)
                lineTo(662f, 795f)
                close()
                moveTo(511f, 686f)
                quadTo(491f, 706f, 484.5f, 735f)
                quadTo(478f, 764f, 495f, 792f)
                quadTo(498f, 797f, 503f, 802.5f)
                quadTo(508f, 808f, 513f, 813f)
                lineTo(535f, 835f)
                quadTo(464f, 847f, 396.5f, 829.5f)
                quadTo(329f, 812f, 274f, 765f)
                quadTo(221f, 720f, 190.5f, 657f)
                quadTo(160f, 594f, 160f, 520f)
                quadTo(160f, 411f, 223.5f, 307f)
                quadTo(287f, 203f, 399f, 127f)
                quadTo(425f, 110f, 452.5f, 125f)
                quadTo(480f, 140f, 480f, 172f)
                quadTo(480f, 217f, 500f, 254.5f)
                quadTo(520f, 292f, 561f, 292f)
                quadTo(579f, 292f, 595f, 284f)
                quadTo(611f, 276f, 622f, 262f)
                quadTo(630f, 252f, 642f, 250.5f)
                quadTo(654f, 249f, 664f, 256f)
                quadTo(733f, 305f, 770f, 386f)
                quadTo(807f, 467f, 799f, 555f)
                quadTo(798f, 565f, 793.5f, 574f)
                quadTo(789f, 583f, 782f, 590f)
                lineTo(662f, 710f)
                lineTo(637f, 685f)
                quadTo(605f, 653f, 569.5f, 657.5f)
                quadTo(534f, 662f, 511f, 686f)
                close()
            }
        }.build()
        return _FireCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FireCheck: ImageVector? = null
