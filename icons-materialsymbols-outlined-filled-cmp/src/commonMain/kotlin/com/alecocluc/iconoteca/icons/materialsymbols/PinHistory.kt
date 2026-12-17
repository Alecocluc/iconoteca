package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PinHistory: ImageVector
    get() {
        if (_PinHistory != null) {
            return _PinHistory!!
        }
        _PinHistory = ImageVector.Builder(
            name = "PinHistory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(563f, 526f)
                lineTo(450f, 414f)
                lineTo(450f, 244f)
                lineTo(510f, 244f)
                lineTo(510f, 389f)
                lineTo(605f, 484f)
                lineTo(563f, 526f)
                close()
                moveTo(160f, 404f)
                lineTo(219f, 404f)
                quadTo(220f, 442f, 231f, 477.5f)
                quadTo(242f, 513f, 263f, 544f)
                quadTo(294f, 590f, 334f, 628f)
                quadTo(374f, 666f, 412f, 708f)
                quadTo(431f, 728f, 447.5f, 750f)
                quadTo(464f, 772f, 479f, 795f)
                quadTo(493f, 772f, 509f, 750.5f)
                quadTo(525f, 729f, 545f, 708f)
                quadTo(583f, 668f, 623.5f, 630f)
                quadTo(664f, 592f, 696f, 545f)
                quadTo(717f, 513f, 728.5f, 476.5f)
                quadTo(740f, 440f, 740f, 401f)
                quadTo(741f, 292f, 664.5f, 216f)
                quadTo(588f, 140f, 479f, 140f)
                quadTo(417f, 140f, 362.5f, 167f)
                quadTo(308f, 194f, 272f, 244f)
                lineTo(344f, 244f)
                lineTo(344f, 304f)
                lineTo(160f, 304f)
                lineTo(160f, 120f)
                lineTo(220f, 120f)
                lineTo(220f, 215f)
                quadTo(265f, 151f, 333f, 115.5f)
                quadTo(401f, 80f, 479f, 80f)
                quadTo(613f, 80f, 706.5f, 173.5f)
                quadTo(800f, 267f, 800f, 401f)
                quadTo(800f, 449f, 786f, 494f)
                quadTo(772f, 539f, 746f, 578f)
                quadTo(710f, 632f, 663f, 676f)
                quadTo(616f, 720f, 574f, 768f)
                quadTo(558f, 787f, 544.5f, 806f)
                quadTo(531f, 825f, 520f, 846f)
                lineTo(513f, 860f)
                quadTo(508f, 870f, 499f, 875f)
                quadTo(490f, 880f, 480f, 880f)
                quadTo(469f, 880f, 460f, 874.5f)
                quadTo(451f, 869f, 446f, 860f)
                lineTo(439f, 846f)
                quadTo(428f, 825f, 415f, 805.5f)
                quadTo(402f, 786f, 386f, 768f)
                quadTo(344f, 718f, 296f, 675.5f)
                quadTo(248f, 633f, 213f, 578f)
                quadTo(186f, 540f, 173f, 496f)
                quadTo(160f, 452f, 160f, 404f)
                close()
            }
        }.build()
        return _PinHistory!!
    }

@Suppress("ObjectPropertyName")
private var _PinHistory: ImageVector? = null
