package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Raven: ImageVector
    get() {
        if (_Raven != null) {
            return _Raven!!
        }
        _Raven = ImageVector.Builder(
            name = "Raven",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.5f, 212.5f)
                quadTo(204f, 221f, 204f, 234f)
                quadTo(204f, 247f, 212.5f, 255.5f)
                quadTo(221f, 264f, 234f, 264f)
                quadTo(247f, 264f, 255f, 255.5f)
                quadTo(263f, 247f, 263f, 234f)
                quadTo(263f, 221f, 255f, 212.5f)
                quadTo(247f, 204f, 234f, 204f)
                quadTo(221f, 204f, 212.5f, 212.5f)
                close()
                moveTo(391f, 716f)
                lineTo(335f, 850f)
                quadTo(330f, 861f, 318.5f, 865.5f)
                quadTo(307f, 870f, 296f, 865f)
                quadTo(285f, 860f, 280f, 849f)
                quadTo(275f, 838f, 280f, 827f)
                lineTo(329f, 709f)
                quadTo(219f, 685f, 149.5f, 597.5f)
                quadTo(80f, 510f, 80f, 398f)
                lineTo(80f, 233f)
                quadTo(80f, 169f, 125f, 124.5f)
                quadTo(170f, 80f, 234f, 80f)
                quadTo(251f, 80f, 267f, 84f)
                quadTo(283f, 88f, 299f, 95f)
                lineTo(498f, 177f)
                quadTo(508f, 181f, 507.5f, 191f)
                quadTo(507f, 201f, 497f, 205f)
                lineTo(387f, 246f)
                lineTo(387f, 322f)
                lineTo(717f, 532f)
                lineTo(398f, 532f)
                quadTo(353f, 532f, 320.5f, 503.5f)
                quadTo(288f, 475f, 288f, 432f)
                quadTo(288f, 419f, 279.5f, 410.5f)
                quadTo(271f, 402f, 258f, 402f)
                quadTo(245f, 402f, 236.5f, 410.5f)
                quadTo(228f, 419f, 228f, 432f)
                quadTo(228f, 463f, 239.5f, 490f)
                quadTo(251f, 517f, 271f, 538f)
                quadTo(294f, 563f, 327f, 577.5f)
                quadTo(360f, 592f, 398f, 592f)
                lineTo(812f, 592f)
                lineTo(840f, 610f)
                lineTo(871f, 756f)
                quadTo(875f, 773f, 863.5f, 786.5f)
                quadTo(852f, 800f, 835f, 800f)
                lineTo(823f, 800f)
                quadTo(812f, 800f, 803.5f, 794.5f)
                quadTo(795f, 789f, 790f, 779f)
                lineTo(762f, 716f)
                lineTo(552f, 716f)
                lineTo(552f, 850f)
                quadTo(552f, 863f, 543.5f, 871.5f)
                quadTo(535f, 880f, 522f, 880f)
                quadTo(509f, 880f, 500.5f, 871.5f)
                quadTo(492f, 863f, 492f, 850f)
                lineTo(492f, 716f)
                lineTo(391f, 716f)
                close()
            }
        }.build()
        return _Raven!!
    }

@Suppress("ObjectPropertyName")
private var _Raven: ImageVector? = null
