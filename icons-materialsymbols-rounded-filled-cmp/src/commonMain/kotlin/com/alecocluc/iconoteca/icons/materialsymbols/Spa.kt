package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Spa: ImageVector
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
                moveTo(431f, 871f)
                quadTo(296f, 839f, 198.5f, 737f)
                quadTo(101f, 635f, 83f, 461f)
                quadTo(82f, 450f, 85f, 441.5f)
                quadTo(88f, 433f, 95f, 427f)
                quadTo(102f, 421f, 111f, 417.5f)
                quadTo(120f, 414f, 130f, 416f)
                quadTo(307f, 440f, 396.5f, 556f)
                quadTo(486f, 672f, 483f, 830f)
                quadTo(483f, 841f, 479f, 849f)
                quadTo(475f, 857f, 467f, 863f)
                quadTo(460f, 868f, 451f, 870.5f)
                quadTo(442f, 873f, 431f, 871f)
                close()
                moveTo(479f, 574f)
                quadTo(457f, 536f, 418.5f, 491.5f)
                quadTo(380f, 447f, 337f, 430f)
                quadTo(339f, 366f, 372f, 278f)
                quadTo(405f, 190f, 450f, 121f)
                quadTo(456f, 112f, 464f, 108f)
                quadTo(472f, 104f, 480f, 104f)
                quadTo(488f, 104f, 496.5f, 108f)
                quadTo(505f, 112f, 510f, 121f)
                quadTo(556f, 190f, 588.5f, 278.5f)
                quadTo(621f, 367f, 623f, 430f)
                quadTo(581f, 447f, 540.5f, 491.5f)
                quadTo(500f, 536f, 479f, 574f)
                close()
                moveTo(541f, 868f)
                quadTo(546f, 811f, 538.5f, 748.5f)
                quadTo(531f, 686f, 513f, 638f)
                quadTo(548f, 560f, 627.5f, 497f)
                quadTo(707f, 434f, 830f, 416f)
                quadTo(841f, 414f, 849.5f, 417.5f)
                quadTo(858f, 421f, 865f, 427f)
                quadTo(872f, 433f, 875.5f, 441.5f)
                quadTo(879f, 450f, 877f, 461f)
                quadTo(860f, 632f, 765f, 732f)
                quadTo(670f, 832f, 541f, 868f)
                close()
            }
        }.build()
        return _Spa!!
    }

@Suppress("ObjectPropertyName")
private var _Spa: ImageVector? = null
