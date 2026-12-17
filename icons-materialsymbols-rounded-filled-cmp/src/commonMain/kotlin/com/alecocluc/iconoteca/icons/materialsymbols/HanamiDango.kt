package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HanamiDango: ImageVector
    get() {
        if (_HanamiDango != null) {
            return _HanamiDango!!
        }
        _HanamiDango = ImageVector.Builder(
            name = "HanamiDango",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(772f, 814f)
                quadTo(724f, 848f, 664f, 843f)
                quadTo(604f, 838f, 561f, 795f)
                quadTo(529f, 763f, 518.5f, 722.5f)
                quadTo(508f, 682f, 517f, 641f)
                quadTo(477f, 650f, 436f, 639f)
                quadTo(395f, 628f, 364f, 597f)
                quadTo(332f, 565f, 321.5f, 524.5f)
                quadTo(311f, 484f, 320f, 443f)
                quadTo(280f, 452f, 239.5f, 441.5f)
                quadTo(199f, 431f, 167f, 399f)
                quadTo(124f, 356f, 119f, 296.5f)
                quadTo(114f, 237f, 147f, 189f)
                lineTo(81f, 123f)
                quadTo(72f, 114f, 72.5f, 102f)
                quadTo(73f, 90f, 82f, 81f)
                quadTo(91f, 72f, 103f, 72f)
                quadTo(115f, 72f, 124f, 81f)
                lineTo(189f, 146f)
                quadTo(237f, 113f, 296.5f, 118f)
                quadTo(356f, 123f, 399f, 166f)
                quadTo(431f, 198f, 442f, 238.5f)
                quadTo(453f, 279f, 444f, 319f)
                quadTo(485f, 310f, 525.5f, 320.5f)
                quadTo(566f, 331f, 598f, 363f)
                quadTo(630f, 395f, 640.5f, 435.5f)
                quadTo(651f, 476f, 642f, 517f)
                quadTo(682f, 508f, 723f, 519f)
                quadTo(764f, 530f, 795f, 561f)
                quadTo(838f, 604f, 842.5f, 663.5f)
                quadTo(847f, 723f, 814f, 771f)
                lineTo(880f, 837f)
                quadTo(889f, 846f, 888.5f, 858f)
                quadTo(888f, 870f, 879f, 879f)
                quadTo(870f, 888f, 858f, 888f)
                quadTo(846f, 888f, 837f, 879f)
                lineTo(772f, 814f)
                close()
            }
        }.build()
        return _HanamiDango!!
    }

@Suppress("ObjectPropertyName")
private var _HanamiDango: ImageVector? = null
