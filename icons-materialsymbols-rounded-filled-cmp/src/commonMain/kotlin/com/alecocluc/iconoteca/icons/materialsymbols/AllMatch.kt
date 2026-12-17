package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AllMatch: ImageVector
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
                moveTo(140f, 800f)
                quadTo(121f, 800f, 113.5f, 783.5f)
                quadTo(106f, 767f, 117f, 752f)
                lineTo(323f, 480f)
                lineTo(117f, 208f)
                quadTo(106f, 193f, 113.5f, 176.5f)
                quadTo(121f, 160f, 140f, 160f)
                lineTo(607f, 160f)
                quadTo(621.25f, 160f, 634f, 166.37f)
                quadTo(646.75f, 172.75f, 655f, 184f)
                lineTo(857f, 450f)
                quadTo(869f, 466f, 858.5f, 480.5f)
                quadTo(848f, 495f, 833f, 489f)
                quadTo(810f, 479f, 784.5f, 474f)
                quadTo(759f, 469f, 733f, 469f)
                quadTo(625f, 469f, 548f, 550.5f)
                quadTo(471f, 632f, 471f, 740f)
                quadTo(471f, 746.75f, 471.5f, 753.5f)
                quadTo(472f, 760.25f, 473f, 766.25f)
                quadTo(475f, 779.75f, 467.5f, 789.87f)
                quadTo(460f, 800f, 446f, 800f)
                lineTo(140f, 800f)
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
                moveTo(725f, 800f)
                lineTo(822f, 704f)
                quadTo(831f, 695f, 831f, 683f)
                quadTo(831f, 671f, 822f, 662f)
                quadTo(813f, 653f, 801f, 653.5f)
                quadTo(789f, 654f, 780f, 662f)
                lineTo(704f, 736f)
                lineTo(686f, 718f)
                quadTo(677f, 709f, 665f, 709.5f)
                quadTo(653f, 710f, 644f, 719f)
                quadTo(636f, 728f, 635.5f, 740f)
                quadTo(635f, 752f, 644f, 761f)
                lineTo(683f, 800f)
                quadTo(692f, 809f, 704f, 809f)
                quadTo(716f, 809f, 725f, 800f)
                close()
            }
        }.build()
        return _AllMatch!!
    }

@Suppress("ObjectPropertyName")
private var _AllMatch: ImageVector? = null
