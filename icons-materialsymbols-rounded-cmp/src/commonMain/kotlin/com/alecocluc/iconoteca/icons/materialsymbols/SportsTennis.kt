package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SportsTennis: ImageVector
    get() {
        if (_SportsTennis != null) {
            return _SportsTennis!!
        }
        _SportsTennis = ImageVector.Builder(
            name = "SportsTennis",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 568f)
                quadTo(431f, 568f, 380.5f, 581f)
                quadTo(330f, 594f, 297f, 627f)
                lineTo(144f, 780f)
                quadTo(135f, 789f, 123f, 788.5f)
                quadTo(111f, 788f, 102f, 779f)
                quadTo(93f, 770f, 93f, 757.5f)
                quadTo(93f, 745f, 102f, 736f)
                lineTo(254f, 584f)
                quadTo(287f, 551f, 301f, 501.5f)
                quadTo(315f, 452f, 315f, 363f)
                quadTo(315f, 306f, 340f, 251f)
                quadTo(365f, 196f, 416f, 145f)
                quadTo(504f, 57f, 609f, 45f)
                quadTo(714f, 33f, 782f, 101f)
                quadTo(850f, 169f, 838f, 275f)
                quadTo(826f, 381f, 738f, 469f)
                quadTo(687f, 520f, 632f, 544f)
                quadTo(577f, 568f, 520f, 568f)
                close()
                moveTo(413f, 469f)
                quadTo(462f, 518f, 546f, 505.5f)
                quadTo(630f, 493f, 697f, 426f)
                quadTo(764f, 359f, 777f, 276.5f)
                quadTo(790f, 194f, 741f, 145f)
                quadTo(692f, 96f, 608.5f, 108.5f)
                quadTo(525f, 121f, 458f, 188f)
                quadTo(391f, 255f, 377.5f, 337.5f)
                quadTo(364f, 420f, 413f, 469f)
                close()
                moveTo(634f, 878f)
                quadTo(592f, 836f, 592f, 776f)
                quadTo(592f, 716f, 634f, 674f)
                quadTo(676f, 632f, 736f, 632f)
                quadTo(796f, 632f, 838f, 674f)
                quadTo(880f, 716f, 880f, 776f)
                quadTo(880f, 836f, 838f, 878f)
                quadTo(796f, 920f, 736f, 920f)
                quadTo(676f, 920f, 634f, 878f)
                close()
                moveTo(796f, 836f)
                quadTo(820f, 812f, 820f, 776f)
                quadTo(820f, 740f, 796f, 716f)
                quadTo(772f, 692f, 736f, 692f)
                quadTo(700f, 692f, 676f, 716f)
                quadTo(652f, 740f, 652f, 776f)
                quadTo(652f, 812f, 676f, 836f)
                quadTo(700f, 860f, 736f, 860f)
                quadTo(772f, 860f, 796f, 836f)
                close()
                moveTo(736f, 776f)
                close()
            }
        }.build()
        return _SportsTennis!!
    }

@Suppress("ObjectPropertyName")
private var _SportsTennis: ImageVector? = null
