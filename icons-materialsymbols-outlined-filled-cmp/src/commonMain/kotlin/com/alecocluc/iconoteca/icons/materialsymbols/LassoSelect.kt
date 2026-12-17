package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LassoSelect: ImageVector
    get() {
        if (_LassoSelect != null) {
            return _LassoSelect!!
        }
        _LassoSelect = ImageVector.Builder(
            name = "LassoSelect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141f, 442f)
                lineTo(81f, 436f)
                quadTo(86f, 390f, 101f, 346f)
                quadTo(116f, 302f, 141f, 264f)
                lineTo(192f, 297f)
                quadTo(173f, 331f, 160f, 367.5f)
                quadTo(147f, 404f, 141f, 442f)
                close()
                moveTo(196f, 759f)
                quadTo(164f, 728f, 139.5f, 690f)
                quadTo(115f, 652f, 101f, 607f)
                lineTo(159f, 588f)
                quadTo(172f, 625f, 192f, 657f)
                quadTo(212f, 689f, 239f, 716f)
                lineTo(196f, 759f)
                close()
                moveTo(298f, 191f)
                lineTo(265f, 140f)
                quadTo(305f, 115f, 347.5f, 100.5f)
                quadTo(390f, 86f, 438f, 80f)
                lineTo(444f, 140f)
                quadTo(403f, 145f, 368.5f, 157.5f)
                quadTo(334f, 170f, 298f, 191f)
                close()
                moveTo(488f, 878f)
                quadTo(450f, 878f, 414f, 872f)
                quadTo(378f, 866f, 346f, 855f)
                lineTo(368f, 797f)
                quadTo(395f, 807f, 427f, 812f)
                quadTo(459f, 817f, 488f, 818f)
                lineTo(488f, 878f)
                close()
                moveTo(720f, 243f)
                quadTo(691f, 214f, 658f, 192.5f)
                quadTo(625f, 171f, 587f, 158f)
                lineTo(608f, 101f)
                quadTo(655f, 117f, 693.5f, 142.5f)
                quadTo(732f, 168f, 763f, 200f)
                lineTo(720f, 243f)
                close()
                moveTo(813f, 843f)
                lineTo(682f, 712f)
                lineTo(682f, 842f)
                lineTo(622f, 842f)
                lineTo(622f, 610f)
                lineTo(854f, 610f)
                lineTo(854f, 670f)
                lineTo(724f, 670f)
                lineTo(855f, 801f)
                lineTo(813f, 843f)
                close()
                moveTo(819f, 476f)
                quadTo(818f, 447f, 813.5f, 417f)
                quadTo(809f, 387f, 797f, 360f)
                lineTo(855f, 342f)
                quadTo(867f, 374f, 873f, 407.5f)
                quadTo(879f, 441f, 879f, 476f)
                lineTo(819f, 476f)
                close()
            }
        }.build()
        return _LassoSelect!!
    }

@Suppress("ObjectPropertyName")
private var _LassoSelect: ImageVector? = null
