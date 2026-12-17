package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MovieSpeaker: ImageVector
    get() {
        if (_MovieSpeaker != null) {
            return _MovieSpeaker!!
        }
        _MovieSpeaker = ImageVector.Builder(
            name = "MovieSpeaker",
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
                lineTo(880f, 372f)
                lineTo(140f, 372f)
                lineTo(140f, 740f)
                lineTo(340f, 740f)
                lineTo(340f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(628f, 882f)
                lineTo(519f, 773f)
                lineTo(400f, 773f)
                lineTo(400f, 629f)
                lineTo(519f, 629f)
                lineTo(628f, 520f)
                lineTo(628f, 882f)
                close()
                moveTo(728f, 935f)
                lineTo(728f, 874f)
                quadTo(787f, 858f, 823.5f, 810f)
                quadTo(860f, 762f, 860f, 701f)
                quadTo(860f, 640f, 823.5f, 592f)
                quadTo(787f, 544f, 728f, 528f)
                lineTo(728f, 467f)
                quadTo(813f, 481f, 867f, 547.5f)
                quadTo(921f, 614f, 921f, 701f)
                quadTo(921f, 788f, 867f, 854f)
                quadTo(813f, 920f, 728f, 935f)
                close()
                moveTo(728f, 776f)
                lineTo(728f, 626f)
                quadTo(747f, 638f, 758.5f, 657.5f)
                quadTo(770f, 677f, 770f, 701f)
                quadTo(770f, 725f, 758.5f, 744.5f)
                quadTo(747f, 764f, 728f, 776f)
                close()
            }
        }.build()
        return _MovieSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _MovieSpeaker: ImageVector? = null
