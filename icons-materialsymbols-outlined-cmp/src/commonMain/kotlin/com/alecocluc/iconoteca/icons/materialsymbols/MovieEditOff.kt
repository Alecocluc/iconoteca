package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MovieEditOff: ImageVector
    get() {
        if (_MovieEditOff != null) {
            return _MovieEditOff!!
        }
        _MovieEditOff = ImageVector.Builder(
            name = "MovieEditOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(470f, 556f)
                close()
                moveTo(548f, 463f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(372f, 372f)
                lineTo(140f, 372f)
                lineTo(140f, 740f)
                lineTo(500f, 740f)
                lineTo(500f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(880f, 220f)
                lineTo(880f, 372f)
                lineTo(458f, 372f)
                lineTo(246f, 160f)
                lineTo(324f, 160f)
                lineTo(398f, 312f)
                lineTo(528f, 312f)
                lineTo(454f, 160f)
                lineTo(584f, 160f)
                lineTo(658f, 312f)
                lineTo(788f, 312f)
                lineTo(714f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                close()
                moveTo(860f, 577f)
                lineTo(823f, 540f)
                lineTo(860f, 577f)
                close()
                moveTo(804f, 719f)
                lineTo(681f, 596f)
                lineTo(781f, 497f)
                quadTo(790f, 488f, 801f, 484f)
                quadTo(812f, 480f, 823f, 480f)
                quadTo(835f, 480f, 846f, 484.5f)
                quadTo(857f, 489f, 866f, 498f)
                lineTo(903f, 535f)
                quadTo(912f, 544f, 916f, 555f)
                quadTo(920f, 566f, 920f, 577f)
                quadTo(920f, 588f, 915f, 599.5f)
                quadTo(910f, 611f, 902f, 620f)
                lineTo(804f, 719f)
                close()
                moveTo(886f, 886f)
                lineTo(843f, 929f)
                lineTo(718f, 805f)
                lineTo(683f, 840f)
                lineTo(560f, 840f)
                lineTo(560f, 717f)
                lineTo(595f, 682f)
                lineTo(31f, 117f)
                lineTo(74f, 74f)
                lineTo(886f, 886f)
                close()
                moveTo(620f, 780f)
                lineTo(658f, 780f)
                lineTo(675f, 762f)
                lineTo(638f, 725f)
                lineTo(620f, 742f)
                lineTo(620f, 780f)
                close()
            }
        }.build()
        return _MovieEditOff!!
    }

@Suppress("ObjectPropertyName")
private var _MovieEditOff: ImageVector? = null
