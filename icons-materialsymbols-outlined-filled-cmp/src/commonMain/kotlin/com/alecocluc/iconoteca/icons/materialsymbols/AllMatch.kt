package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AllMatch: ImageVector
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
                moveTo(80f, 800f)
                lineTo(323.23f, 480f)
                lineTo(80f, 160f)
                lineTo(607f, 160f)
                quadTo(621.25f, 160f, 634f, 166.37f)
                quadTo(646.75f, 172.75f, 655f, 184f)
                lineTo(880f, 480f)
                lineTo(862f, 504f)
                quadTo(832.58f, 486.87f, 799.79f, 477.94f)
                quadTo(767f, 469f, 733f, 469f)
                quadTo(623.52f, 469f, 547.26f, 545.24f)
                quadTo(471f, 621.48f, 471f, 730f)
                quadTo(471f, 748f, 473f, 765.5f)
                quadTo(475f, 783f, 480f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(590.08f, 874.5f)
                quadTo(531f, 816f, 531f, 731.5f)
                quadTo(531f, 647f, 590.12f, 588f)
                quadTo(649.24f, 529f, 733.12f, 529f)
                quadTo(817f, 529f, 876f, 588f)
                quadTo(935f, 647f, 935f, 731.5f)
                quadTo(935f, 816f, 875.91f, 874.5f)
                quadTo(816.83f, 933f, 733f, 933f)
                quadTo(649.17f, 933f, 590.08f, 874.5f)
                close()
                moveTo(704f, 821f)
                lineTo(843f, 683f)
                lineTo(801f, 641f)
                lineTo(704f, 736f)
                lineTo(665f, 697f)
                lineTo(623f, 740f)
                lineTo(704f, 821f)
                close()
            }
        }.build()
        return _AllMatch!!
    }

@Suppress("ObjectPropertyName")
private var _AllMatch: ImageVector? = null
