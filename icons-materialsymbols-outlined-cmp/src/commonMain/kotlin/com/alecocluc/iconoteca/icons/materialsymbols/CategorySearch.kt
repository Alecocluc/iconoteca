package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CategorySearch: ImageVector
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
                moveTo(80f, 815f)
                lineTo(80f, 511f)
                lineTo(384f, 511f)
                lineTo(384f, 815f)
                lineTo(80f, 815f)
                close()
                moveTo(140f, 755f)
                lineTo(324f, 755f)
                lineTo(324f, 571f)
                lineTo(140f, 571f)
                lineTo(140f, 755f)
                close()
                moveTo(221f, 394f)
                lineTo(441f, 40f)
                lineTo(661f, 394f)
                lineTo(221f, 394f)
                close()
                moveTo(329f, 334f)
                lineTo(553f, 334f)
                lineTo(441f, 153f)
                lineTo(329f, 334f)
                close()
                moveTo(870f, 909f)
                lineTo(769f, 808f)
                quadTo(747f, 823f, 720.89f, 831.5f)
                quadTo(694.78f, 840f, 666f, 840f)
                quadTo(592f, 840f, 542f, 790f)
                quadTo(492f, 740f, 492f, 666f)
                quadTo(492f, 592f, 542f, 542f)
                quadTo(592f, 492f, 666f, 492f)
                quadTo(740f, 492f, 790f, 542f)
                quadTo(840f, 592f, 840f, 666f)
                quadTo(840f, 694f, 832.48f, 718.5f)
                quadTo(824.96f, 743f, 811f, 764f)
                lineTo(913f, 866f)
                lineTo(870f, 909f)
                close()
                moveTo(747f, 746.92f)
                quadTo(780f, 713.83f, 780f, 665.92f)
                quadTo(780f, 618f, 746.92f, 585f)
                quadTo(713.83f, 552f, 665.92f, 552f)
                quadTo(618f, 552f, 585f, 585.08f)
                quadTo(552f, 618.17f, 552f, 666.08f)
                quadTo(552f, 714f, 585.08f, 747f)
                quadTo(618.17f, 780f, 666.08f, 780f)
                quadTo(714f, 780f, 747f, 746.92f)
                close()
                moveTo(324f, 571f)
                close()
                moveTo(441f, 334f)
                close()
            }
        }.build()
        return _CategorySearch!!
    }

@Suppress("ObjectPropertyName")
private var _CategorySearch: ImageVector? = null
