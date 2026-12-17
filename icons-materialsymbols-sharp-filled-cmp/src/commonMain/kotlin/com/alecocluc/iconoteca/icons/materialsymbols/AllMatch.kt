package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AllMatch: ImageVector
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
                lineTo(323f, 480f)
                lineTo(80f, 160f)
                lineTo(637f, 160f)
                lineTo(880f, 480f)
                lineTo(862f, 504f)
                quadTo(833f, 487f, 800f, 478f)
                quadTo(767f, 469f, 733f, 469f)
                quadTo(625f, 469f, 548f, 550.5f)
                quadTo(471f, 632f, 471f, 740f)
                quadTo(472f, 756f, 474f, 771f)
                quadTo(476f, 786f, 480f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(733f, 933f)
                quadTo(650f, 933f, 590.5f, 873f)
                quadTo(531f, 813f, 531f, 732f)
                quadTo(531f, 649f, 590.5f, 589f)
                quadTo(650f, 529f, 733f, 529f)
                quadTo(815f, 529f, 875f, 589f)
                quadTo(935f, 649f, 935f, 732f)
                quadTo(935f, 813f, 875f, 873f)
                quadTo(815f, 933f, 733f, 933f)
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
