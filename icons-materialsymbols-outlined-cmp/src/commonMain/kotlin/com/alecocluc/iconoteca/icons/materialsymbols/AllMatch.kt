package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AllMatch: ImageVector
    get() {
        if (_AllMatch != null) {
            return _AllMatch!!
        }
        _AllMatch = ImageVector.Builder(
            name = "AllMatch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(502f, 480f)
                close()
                moveTo(80f, 800f)
                lineTo(323.23f, 480f)
                lineTo(80f, 160f)
                lineTo(607f, 160f)
                quadTo(621.25f, 160f, 634f, 166.37f)
                quadTo(646.75f, 172.75f, 655f, 184f)
                lineTo(880f, 480f)
                lineTo(862f, 504f)
                quadTo(848f, 496f, 834f, 490f)
                quadTo(820f, 484f, 805f, 479f)
                lineTo(607f, 220f)
                lineTo(200f, 220f)
                lineTo(398f, 480f)
                lineTo(200f, 740f)
                lineTo(471f, 740f)
                quadTo(472f, 756f, 474f, 770.92f)
                quadTo(476f, 785.83f, 480f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(704f, 821f)
                lineTo(843f, 683f)
                lineTo(801f, 641f)
                lineTo(704f, 736f)
                lineTo(665f, 697f)
                lineTo(623f, 740f)
                lineTo(704f, 821f)
                close()
                moveTo(732.5f, 933f)
                quadTo(650f, 933f, 590.5f, 873f)
                quadTo(531f, 813f, 531f, 732f)
                quadTo(531f, 649f, 590.5f, 589f)
                quadTo(650f, 529f, 732.5f, 529f)
                quadTo(815f, 529f, 875f, 589f)
                quadTo(935f, 649f, 935f, 732f)
                quadTo(935f, 813f, 875f, 873f)
                quadTo(815f, 933f, 732.5f, 933f)
                close()
            }
        }.build()
        return _AllMatch!!
    }

@Suppress("ObjectPropertyName")
private var _AllMatch: ImageVector? = null
