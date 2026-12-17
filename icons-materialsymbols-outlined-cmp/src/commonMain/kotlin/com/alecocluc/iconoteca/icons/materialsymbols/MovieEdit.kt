package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MovieEdit: ImageVector
    get() {
        if (_MovieEdit != null) {
            return _MovieEdit!!
        }
        _MovieEdit = ImageVector.Builder(
            name = "MovieEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 740f)
                lineTo(140f, 372f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(214f, 312f)
                lineTo(344f, 312f)
                lineTo(270f, 160f)
                lineTo(359f, 160f)
                lineTo(433f, 312f)
                lineTo(563f, 312f)
                lineTo(489f, 160f)
                lineTo(578f, 160f)
                lineTo(652f, 312f)
                lineTo(782f, 312f)
                lineTo(708f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 420f)
                lineTo(820f, 420f)
                lineTo(820f, 372f)
                lineTo(140f, 372f)
                lineTo(140f, 740f)
                lineTo(500f, 740f)
                lineTo(500f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(560f, 840f)
                lineTo(560f, 717f)
                lineTo(781f, 497f)
                quadTo(790f, 488f, 801f, 484f)
                quadTo(812f, 480f, 823f, 480f)
                quadTo(835f, 480f, 846f, 484.5f)
                quadTo(857f, 489f, 866f, 498f)
                lineTo(903f, 535f)
                quadTo(912f, 544f, 916f, 555f)
                quadTo(920f, 566f, 920f, 577f)
                quadTo(920f, 588f, 915.5f, 599.5f)
                quadTo(911f, 611f, 902f, 620f)
                lineTo(683f, 840f)
                lineTo(560f, 840f)
                close()
                moveTo(860f, 577f)
                lineTo(823f, 540f)
                lineTo(860f, 577f)
                close()
                moveTo(620f, 780f)
                lineTo(658f, 780f)
                lineTo(779f, 658f)
                lineTo(761f, 639f)
                lineTo(742f, 621f)
                lineTo(620f, 742f)
                lineTo(620f, 780f)
                close()
                moveTo(761f, 639f)
                lineTo(742f, 621f)
                lineTo(779f, 658f)
                lineTo(761f, 639f)
                close()
            }
        }.build()
        return _MovieEdit!!
    }

@Suppress("ObjectPropertyName")
private var _MovieEdit: ImageVector? = null
