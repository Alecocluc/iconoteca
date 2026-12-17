package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CarryOnBagInactive: ImageVector
    get() {
        if (_CarryOnBagInactive != null) {
            return _CarryOnBagInactive!!
        }
        _CarryOnBagInactive = ImageVector.Builder(
            name = "CarryOnBagInactive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(778f, 870f)
                lineTo(675f, 767f)
                quadTo(678f, 774f, 680.5f, 781.5f)
                quadTo(683f, 789f, 683f, 800f)
                quadTo(683f, 829f, 662.5f, 849.5f)
                quadTo(642f, 870f, 613f, 870f)
                quadTo(584f, 870f, 563.5f, 850f)
                quadTo(543f, 830f, 543f, 801f)
                quadTo(543f, 772f, 563.5f, 751f)
                quadTo(584f, 730f, 613f, 730f)
                quadTo(625f, 730f, 631f, 732f)
                quadTo(637f, 734f, 645f, 737f)
                lineTo(588f, 680f)
                quadTo(567f, 684f, 549.5f, 694.5f)
                quadTo(532f, 705f, 519f, 722f)
                quadTo(507f, 737f, 499.5f, 758.5f)
                quadTo(492f, 780f, 492f, 801f)
                quadTo(492f, 811f, 486f, 818f)
                quadTo(480f, 825f, 471f, 825f)
                lineTo(348f, 825f)
                lineTo(348f, 441f)
                lineTo(318f, 410f)
                lineTo(318f, 825f)
                lineTo(272f, 825f)
                quadTo(247f, 825f, 229.5f, 808f)
                quadTo(212f, 791f, 212f, 767f)
                lineTo(212f, 356f)
                quadTo(212f, 345f, 215f, 335f)
                quadTo(218f, 325f, 226f, 319f)
                lineTo(109f, 202f)
                quadTo(100f, 193f, 100.5f, 181f)
                quadTo(101f, 169f, 110f, 160f)
                quadTo(119f, 151f, 131.5f, 151f)
                quadTo(144f, 151f, 153f, 160f)
                lineTo(821f, 828f)
                quadTo(830f, 837f, 830f, 849f)
                quadTo(830f, 861f, 821f, 870f)
                quadTo(812f, 879f, 799.5f, 879f)
                quadTo(787f, 879f, 778f, 870f)
                close()
                moveTo(562f, 484f)
                lineTo(425f, 347f)
                quadTo(411f, 333f, 418.5f, 314.5f)
                quadTo(426f, 296f, 446f, 296f)
                lineTo(553f, 296f)
                lineTo(553f, 140f)
                lineTo(499f, 140f)
                quadTo(486f, 140f, 477.5f, 131.5f)
                quadTo(469f, 123f, 469f, 110f)
                quadTo(469f, 97f, 477.5f, 88.5f)
                quadTo(486f, 80f, 499f, 80f)
                lineTo(583f, 80f)
                quadTo(596f, 80f, 604.5f, 88.5f)
                quadTo(613f, 97f, 613f, 110f)
                lineTo(613f, 463f)
                quadTo(613f, 483f, 594.5f, 490.5f)
                quadTo(576f, 498f, 562f, 484f)
                close()
            }
        }.build()
        return _CarryOnBagInactive!!
    }

@Suppress("ObjectPropertyName")
private var _CarryOnBagInactive: ImageVector? = null
