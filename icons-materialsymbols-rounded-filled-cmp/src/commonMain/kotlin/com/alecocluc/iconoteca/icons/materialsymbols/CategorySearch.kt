package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CategorySearch: ImageVector
    get() {
        if (_CategorySearch != null) {
            return _CategorySearch!!
        }
        _CategorySearch = ImageVector.Builder(
            name = "CategorySearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 815f)
                quadTo(97f, 815f, 88.5f, 806.5f)
                quadTo(80f, 798f, 80f, 785f)
                lineTo(80f, 541f)
                quadTo(80f, 528f, 88.5f, 519.5f)
                quadTo(97f, 511f, 110f, 511f)
                lineTo(354f, 511f)
                quadTo(367f, 511f, 375.5f, 519.5f)
                quadTo(384f, 528f, 384f, 541f)
                lineTo(384f, 785f)
                quadTo(384f, 798f, 375.5f, 806.5f)
                quadTo(367f, 815f, 354f, 815f)
                lineTo(110f, 815f)
                close()
                moveTo(607f, 394f)
                lineTo(275f, 394f)
                quadTo(257f, 394f, 248.5f, 378.5f)
                quadTo(240f, 363f, 249f, 348f)
                lineTo(416f, 81f)
                quadTo(425f, 67f, 441f, 67f)
                quadTo(457f, 67f, 466f, 81f)
                lineTo(633f, 348f)
                quadTo(642f, 363f, 633.5f, 378.5f)
                quadTo(625f, 394f, 607f, 394f)
                close()
                moveTo(849f, 887f)
                lineTo(769f, 808f)
                quadTo(747f, 823f, 721f, 831.5f)
                quadTo(695f, 840f, 666f, 840f)
                quadTo(592f, 840f, 542f, 790f)
                quadTo(492f, 740f, 492f, 666f)
                quadTo(492f, 592f, 542f, 542f)
                quadTo(592f, 492f, 666f, 492f)
                quadTo(740f, 492f, 790f, 542f)
                quadTo(840f, 592f, 840f, 666f)
                quadTo(840f, 694f, 832.5f, 718.5f)
                quadTo(825f, 743f, 811f, 764f)
                lineTo(892f, 845f)
                quadTo(901f, 854f, 901f, 866f)
                quadTo(901f, 878f, 892f, 887f)
                quadTo(883f, 896f, 870.5f, 896f)
                quadTo(858f, 896f, 849f, 887f)
                close()
                moveTo(747f, 747f)
                quadTo(780f, 714f, 780f, 666f)
                quadTo(780f, 618f, 747f, 585f)
                quadTo(714f, 552f, 666f, 552f)
                quadTo(618f, 552f, 585f, 585f)
                quadTo(552f, 618f, 552f, 666f)
                quadTo(552f, 714f, 585f, 747f)
                quadTo(618f, 780f, 666f, 780f)
                quadTo(714f, 780f, 747f, 747f)
                close()
            }
        }.build()
        return _CategorySearch!!
    }

@Suppress("ObjectPropertyName")
private var _CategorySearch: ImageVector? = null
