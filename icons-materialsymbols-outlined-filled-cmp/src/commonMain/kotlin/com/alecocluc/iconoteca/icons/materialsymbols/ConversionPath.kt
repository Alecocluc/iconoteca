package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ConversionPath: ImageVector
    get() {
        if (_ConversionPath != null) {
            return _ConversionPath!!
        }
        _ConversionPath = ImageVector.Builder(
            name = "ConversionPath",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(766f, 840f)
                quadTo(725f, 840f, 694.5f, 815.5f)
                quadTo(664f, 791f, 656f, 756f)
                lineTo(443f, 756f)
                quadTo(377f, 756f, 333.5f, 712.5f)
                quadTo(290f, 669f, 290f, 603f)
                quadTo(290f, 537f, 333.5f, 493.5f)
                quadTo(377f, 450f, 443f, 450f)
                lineTo(520f, 450f)
                quadTo(561f, 450f, 587f, 424f)
                quadTo(613f, 398f, 613f, 357f)
                quadTo(613f, 316f, 587f, 290f)
                quadTo(561f, 264f, 520f, 264f)
                lineTo(304f, 264f)
                quadTo(295f, 299f, 265f, 323.5f)
                quadTo(235f, 348f, 194f, 348f)
                quadTo(146f, 348f, 113f, 315f)
                quadTo(80f, 282f, 80f, 234f)
                quadTo(80f, 186f, 113f, 153f)
                quadTo(146f, 120f, 194f, 120f)
                quadTo(235f, 120f, 265f, 144.5f)
                quadTo(295f, 169f, 304f, 204f)
                lineTo(520f, 204f)
                quadTo(586f, 204f, 629.5f, 247.5f)
                quadTo(673f, 291f, 673f, 357f)
                quadTo(673f, 423f, 629.5f, 466.5f)
                quadTo(586f, 510f, 520f, 510f)
                lineTo(443f, 510f)
                quadTo(402f, 510f, 376f, 536f)
                quadTo(350f, 562f, 350f, 603f)
                quadTo(350f, 644f, 376f, 670f)
                quadTo(402f, 696f, 443f, 696f)
                lineTo(656f, 696f)
                quadTo(665f, 661f, 695f, 636.5f)
                quadTo(725f, 612f, 766f, 612f)
                quadTo(814f, 612f, 847f, 645f)
                quadTo(880f, 678f, 880f, 726f)
                quadTo(880f, 774f, 847f, 807f)
                quadTo(814f, 840f, 766f, 840f)
                close()
                moveTo(232.5f, 272.5f)
                quadTo(248f, 257f, 248f, 234f)
                quadTo(248f, 211f, 232.5f, 195.5f)
                quadTo(217f, 180f, 194f, 180f)
                quadTo(171f, 180f, 155.5f, 195.5f)
                quadTo(140f, 211f, 140f, 234f)
                quadTo(140f, 257f, 155.5f, 272.5f)
                quadTo(171f, 288f, 194f, 288f)
                quadTo(217f, 288f, 232.5f, 272.5f)
                close()
            }
        }.build()
        return _ConversionPath!!
    }

@Suppress("ObjectPropertyName")
private var _ConversionPath: ImageVector? = null
