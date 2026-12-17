package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ModeOfTravel: ImageVector
    get() {
        if (_ModeOfTravel != null) {
            return _ModeOfTravel!!
        }
        _ModeOfTravel = ImageVector.Builder(
            name = "ModeOfTravel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(469f, 880f, 460f, 874.5f)
                quadTo(451f, 869f, 446f, 860f)
                lineTo(439f, 846f)
                quadTo(428f, 825f, 415f, 805.5f)
                quadTo(402f, 786f, 386f, 768f)
                quadTo(344f, 718f, 296f, 675.5f)
                quadTo(248f, 633f, 213f, 578f)
                quadTo(185f, 540f, 172.5f, 494.5f)
                quadTo(160f, 449f, 160f, 401f)
                quadTo(160f, 268f, 252.5f, 174f)
                quadTo(345f, 80f, 479f, 80f)
                quadTo(616f, 80f, 706.5f, 185f)
                quadTo(797f, 290f, 797f, 433f)
                lineTo(896f, 336f)
                lineTo(938f, 377f)
                lineTo(767f, 547f)
                lineTo(597f, 377f)
                lineTo(638f, 336f)
                lineTo(737f, 433f)
                quadTo(737f, 316f, 664f, 229f)
                quadTo(591f, 142f, 479f, 140f)
                quadTo(370f, 140f, 294.5f, 216.5f)
                quadTo(219f, 293f, 219f, 401f)
                quadTo(219f, 440f, 230.5f, 476f)
                quadTo(242f, 512f, 263f, 544f)
                quadTo(294f, 590f, 334f, 628f)
                quadTo(374f, 666f, 412f, 708f)
                quadTo(431f, 728f, 447.5f, 750f)
                quadTo(464f, 772f, 479f, 795f)
                quadTo(490f, 775f, 503f, 758f)
                quadTo(516f, 741f, 530f, 724f)
                quadTo(519f, 712f, 514f, 697f)
                quadTo(509f, 682f, 509f, 665f)
                quadTo(509f, 627f, 536f, 600f)
                quadTo(563f, 573f, 601f, 573f)
                quadTo(639f, 573f, 666f, 600f)
                quadTo(693f, 627f, 693f, 665f)
                quadTo(693f, 703f, 666f, 730f)
                quadTo(639f, 757f, 601f, 757f)
                lineTo(593f, 757f)
                quadTo(589f, 757f, 585f, 756f)
                quadTo(566f, 777f, 549f, 799f)
                quadTo(532f, 821f, 520f, 846f)
                lineTo(513f, 860f)
                quadTo(508f, 870f, 499f, 875f)
                quadTo(490f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _ModeOfTravel!!
    }

@Suppress("ObjectPropertyName")
private var _ModeOfTravel: ImageVector? = null
