package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HomeMini: ImageVector
    get() {
        if (_HomeMini != null) {
            return _HomeMini!!
        }
        _HomeMini = ImageVector.Builder(
            name = "HomeMini",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 760f)
                quadTo(240f, 760f, 160f, 677.5f)
                quadTo(80f, 595f, 80f, 480f)
                quadTo(80f, 442f, 98.5f, 394f)
                quadTo(117f, 346f, 162.5f, 302.5f)
                quadTo(208f, 259f, 285.5f, 229.5f)
                quadTo(363f, 200f, 480f, 200f)
                quadTo(597f, 200f, 674.5f, 229.5f)
                quadTo(752f, 259f, 797.5f, 302.5f)
                quadTo(843f, 346f, 861.5f, 394f)
                quadTo(880f, 442f, 880f, 480f)
                quadTo(880f, 595f, 797.5f, 677.5f)
                quadTo(715f, 760f, 600f, 760f)
                lineTo(350f, 760f)
                close()
                moveTo(353f, 700f)
                lineTo(597f, 700f)
                quadTo(678f, 700f, 735f, 656f)
                quadTo(792f, 612f, 812f, 540f)
                lineTo(148f, 540f)
                quadTo(166f, 612f, 221.5f, 656f)
                quadTo(277f, 700f, 353f, 700f)
                close()
                moveTo(480f, 540f)
                close()
                moveTo(480f, 510f)
                close()
                moveTo(140f, 480f)
                lineTo(820f, 480f)
                quadTo(820f, 448f, 803f, 409.5f)
                quadTo(786f, 371f, 746.5f, 338f)
                quadTo(707f, 305f, 641.5f, 282.5f)
                quadTo(576f, 260f, 480f, 260f)
                quadTo(384f, 260f, 318.5f, 282.5f)
                quadTo(253f, 305f, 213.5f, 338f)
                quadTo(174f, 371f, 157f, 409.5f)
                quadTo(140f, 448f, 140f, 480f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _HomeMini!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMini: ImageVector? = null
