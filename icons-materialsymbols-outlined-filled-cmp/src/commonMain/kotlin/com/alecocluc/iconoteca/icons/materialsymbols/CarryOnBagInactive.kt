package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CarryOnBagInactive: ImageVector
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
                moveTo(799f, 892f)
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
                quadTo(545f, 688f, 519f, 722f)
                quadTo(493f, 756f, 493f, 800f)
                lineTo(493f, 812.5f)
                quadTo(493f, 819f, 495f, 825f)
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
                lineTo(88f, 181f)
                lineTo(131f, 138f)
                lineTo(842f, 849f)
                lineTo(799f, 892f)
                close()
                moveTo(613f, 535f)
                lineTo(374f, 296f)
                lineTo(553f, 296f)
                lineTo(553f, 140f)
                lineTo(529f, 140f)
                quadTo(504f, 140f, 486.5f, 122.5f)
                quadTo(469f, 105f, 469f, 80f)
                lineTo(613f, 80f)
                lineTo(613f, 535f)
                close()
            }
        }.build()
        return _CarryOnBagInactive!!
    }

@Suppress("ObjectPropertyName")
private var _CarryOnBagInactive: ImageVector? = null
