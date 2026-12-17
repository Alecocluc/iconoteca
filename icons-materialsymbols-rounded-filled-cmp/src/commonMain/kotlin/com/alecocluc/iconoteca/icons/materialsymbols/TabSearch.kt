package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TabSearch: ImageVector
    get() {
        if (_TabSearch != null) {
            return _TabSearch!!
        }
        _TabSearch = ImageVector.Builder(
            name = "TabSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 482f)
                quadTo(880f, 493f, 869f, 496f)
                quadTo(858f, 499f, 851f, 489f)
                quadTo(819f, 447f, 771.5f, 423.5f)
                quadTo(724f, 400f, 670f, 400f)
                lineTo(820f, 400f)
                lineTo(820f, 220f)
                lineTo(524f, 220f)
                lineTo(524f, 400f)
                lineTo(670f, 400f)
                quadTo(574f, 400f, 507f, 467f)
                quadTo(440f, 534f, 440f, 630f)
                quadTo(440f, 667f, 451f, 702f)
                quadTo(462f, 737f, 484f, 766f)
                quadTo(492f, 777f, 487f, 788.5f)
                quadTo(482f, 800f, 469f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(670f, 800f)
                quadTo(599f, 800f, 549.5f, 750.5f)
                quadTo(500f, 701f, 500f, 630f)
                quadTo(500f, 559f, 549.5f, 509.5f)
                quadTo(599f, 460f, 670f, 460f)
                quadTo(741f, 460f, 790.5f, 509.5f)
                quadTo(840f, 559f, 840f, 630f)
                quadTo(840f, 656f, 833.5f, 682f)
                quadTo(827f, 708f, 810f, 728f)
                lineTo(899f, 817f)
                quadTo(908f, 826f, 908f, 838f)
                quadTo(908f, 850f, 899f, 859f)
                quadTo(890f, 868f, 878f, 868f)
                quadTo(866f, 868f, 857f, 859f)
                lineTo(768f, 770f)
                quadTo(747f, 787f, 721.5f, 793.5f)
                quadTo(696f, 800f, 670f, 800f)
                close()
                moveTo(748f, 708f)
                quadTo(780f, 676f, 780f, 630f)
                quadTo(780f, 584f, 748f, 552f)
                quadTo(716f, 520f, 670f, 520f)
                quadTo(624f, 520f, 592f, 552f)
                quadTo(560f, 584f, 560f, 630f)
                quadTo(560f, 676f, 592f, 708f)
                quadTo(624f, 740f, 670f, 740f)
                quadTo(716f, 740f, 748f, 708f)
                close()
            }
        }.build()
        return _TabSearch!!
    }

@Suppress("ObjectPropertyName")
private var _TabSearch: ImageVector? = null
