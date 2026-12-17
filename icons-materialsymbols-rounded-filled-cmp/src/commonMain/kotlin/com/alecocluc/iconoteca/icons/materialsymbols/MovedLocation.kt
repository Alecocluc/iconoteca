package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MovedLocation: ImageVector
    get() {
        if (_MovedLocation != null) {
            return _MovedLocation!!
        }
        _MovedLocation = ImageVector.Builder(
            name = "MovedLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(785f, 371f)
                quadTo(684f, 354f, 596.5f, 384f)
                quadTo(509f, 414f, 435f, 486f)
                quadTo(480f, 383f, 576.5f, 326.5f)
                quadTo(673f, 270f, 786f, 270f)
                lineTo(713f, 197f)
                quadTo(704f, 188f, 704f, 176f)
                quadTo(704f, 164f, 713f, 155f)
                quadTo(722f, 146f, 734f, 146f)
                quadTo(746f, 146f, 755f, 155f)
                lineTo(899f, 299f)
                quadTo(908f, 308f, 908f, 320f)
                quadTo(908f, 332f, 899f, 341f)
                lineTo(755f, 485f)
                quadTo(746f, 494f, 734f, 494f)
                quadTo(722f, 494f, 713f, 485f)
                quadTo(704f, 476f, 704f, 464f)
                quadTo(704f, 452f, 713f, 443f)
                lineTo(785f, 371f)
                close()
                moveTo(160f, 408f)
                quadTo(160f, 265f, 253f, 172.5f)
                quadTo(346f, 80f, 480f, 80f)
                quadTo(515f, 80f, 550f, 87.5f)
                quadTo(585f, 95f, 617f, 110f)
                quadTo(628f, 115f, 632.5f, 126.5f)
                quadTo(637f, 138f, 632f, 149f)
                quadTo(627f, 160f, 615.5f, 164.5f)
                quadTo(604f, 169f, 593f, 164f)
                quadTo(567f, 152f, 538f, 146f)
                quadTo(509f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215f)
                quadTo(220f, 290f, 220f, 408f)
                quadTo(220f, 491f, 286f, 587.5f)
                quadTo(352f, 684f, 480f, 801f)
                quadTo(533f, 753f, 578f, 698f)
                quadTo(623f, 643f, 665f, 582f)
                quadTo(672f, 571f, 683.5f, 568f)
                quadTo(695f, 565f, 706f, 571f)
                quadTo(717f, 577f, 720f, 589f)
                quadTo(723f, 601f, 716f, 612f)
                quadTo(673f, 676f, 626f, 732f)
                quadTo(579f, 788f, 524f, 840f)
                quadTo(515f, 849f, 503.5f, 853.5f)
                quadTo(492f, 858f, 480f, 858f)
                quadTo(468f, 858f, 456.5f, 853.5f)
                quadTo(445f, 849f, 435f, 840f)
                quadTo(301f, 719f, 230.5f, 612.5f)
                quadTo(160f, 506f, 160f, 408f)
                close()
            }
        }.build()
        return _MovedLocation!!
    }

@Suppress("ObjectPropertyName")
private var _MovedLocation: ImageVector? = null
