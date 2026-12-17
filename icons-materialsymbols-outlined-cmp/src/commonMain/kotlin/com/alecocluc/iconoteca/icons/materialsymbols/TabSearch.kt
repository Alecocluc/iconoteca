package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TabSearch: ImageVector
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
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844.75f, 160f, 862.38f, 177.62f)
                quadTo(880f, 195.25f, 880f, 220f)
                lineTo(880f, 400f)
                lineTo(520f, 400f)
                lineTo(520f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(440f, 740f)
                lineTo(440f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 400f)
                lineTo(140f, 456f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(878f, 880f)
                lineTo(768f, 770f)
                quadTo(747f, 787f, 721.5f, 793.5f)
                quadTo(696f, 800f, 670f, 800f)
                quadTo(599.17f, 800f, 549.58f, 750.38f)
                quadTo(500f, 700.76f, 500f, 629.88f)
                quadTo(500f, 559f, 549.62f, 509.5f)
                quadTo(599.24f, 460f, 670.12f, 460f)
                quadTo(741f, 460f, 790.5f, 509.58f)
                quadTo(840f, 559.17f, 840f, 630f)
                quadTo(840f, 656f, 833.5f, 682f)
                quadTo(827f, 708f, 810f, 728f)
                lineTo(920f, 838f)
                lineTo(878f, 880f)
                close()
                moveTo(748f, 708.14f)
                quadTo(780f, 676.28f, 780f, 630.14f)
                quadTo(780f, 584f, 748.14f, 552f)
                quadTo(716.28f, 520f, 670.14f, 520f)
                quadTo(624f, 520f, 592f, 551.86f)
                quadTo(560f, 583.72f, 560f, 629.86f)
                quadTo(560f, 676f, 591.86f, 708f)
                quadTo(623.72f, 740f, 669.86f, 740f)
                quadTo(716f, 740f, 748f, 708.14f)
                close()
            }
        }.build()
        return _TabSearch!!
    }

@Suppress("ObjectPropertyName")
private var _TabSearch: ImageVector? = null
