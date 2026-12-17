package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AllMatch: ImageVector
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
                moveTo(117f, 208f)
                quadTo(106f, 193f, 113.5f, 176.5f)
                quadTo(121f, 160f, 140f, 160f)
                lineTo(607f, 160f)
                quadTo(621.25f, 160f, 634f, 166.37f)
                quadTo(646.75f, 172.75f, 655f, 184f)
                lineTo(848f, 437f)
                quadTo(859f, 452f, 850.89f, 468.5f)
                quadTo(842.79f, 485f, 824.37f, 485f)
                quadTo(817f, 485f, 811f, 481.5f)
                quadTo(805f, 478f, 800f, 473f)
                lineTo(607f, 220f)
                lineTo(200f, 220f)
                lineTo(370f, 444f)
                quadTo(382f, 459.68f, 382f, 479.84f)
                quadTo(382f, 500f, 370f, 516f)
                lineTo(200f, 740f)
                lineTo(446f, 740f)
                quadTo(456.95f, 740f, 464.97f, 747f)
                quadTo(473f, 754f, 475f, 765f)
                quadTo(477f, 779f, 468.5f, 789.5f)
                quadTo(460f, 800f, 446f, 800f)
                lineTo(140f, 800f)
                quadTo(121f, 800f, 113.5f, 783.5f)
                quadTo(106f, 767f, 117f, 752f)
                lineTo(323f, 480f)
                lineTo(117f, 208f)
                close()
                moveTo(704f, 736f)
                lineTo(686f, 718f)
                quadTo(677f, 709f, 665f, 709.5f)
                quadTo(653f, 710f, 644f, 719f)
                quadTo(635f, 728f, 635f, 740f)
                quadTo(635f, 752f, 644f, 761f)
                lineTo(683f, 800f)
                quadTo(692f, 809f, 704f, 809f)
                quadTo(716f, 809f, 725f, 800f)
                lineTo(822f, 704f)
                quadTo(831f, 695f, 831f, 683f)
                quadTo(831f, 671f, 822f, 662f)
                quadTo(813f, 653f, 801f, 653.5f)
                quadTo(789f, 654f, 780f, 662f)
                lineTo(704f, 736f)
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
