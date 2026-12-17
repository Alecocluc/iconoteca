package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RocketLaunch: ImageVector
    get() {
        if (_RocketLaunch != null) {
            return _RocketLaunch!!
        }
        _RocketLaunch = ImageVector.Builder(
            name = "RocketLaunch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(98f, 423f)
                lineTo(266f, 255f)
                quadTo(280f, 241f, 299f, 235f)
                quadTo(318f, 229f, 338f, 233f)
                lineTo(415f, 247f)
                quadTo(360f, 309f, 326f, 364.5f)
                quadTo(292f, 420f, 263f, 494f)
                lineTo(98f, 423f)
                close()
                moveTo(300f, 512f)
                quadTo(327f, 439f, 368f, 374.5f)
                quadTo(409f, 310f, 461f, 258f)
                quadTo(549f, 170f, 662f, 126.5f)
                quadTo(775f, 83f, 873f, 100f)
                quadTo(890f, 198f, 847f, 311f)
                quadTo(804f, 424f, 716f, 512f)
                quadTo(664f, 564f, 599f, 605f)
                quadTo(534f, 646f, 461f, 673f)
                lineTo(300f, 512f)
                close()
                moveTo(635.5f, 407f)
                quadTo(665f, 407f, 685f, 387f)
                quadTo(705f, 367f, 705f, 337.5f)
                quadTo(705f, 308f, 685f, 288f)
                quadTo(665f, 268f, 635.5f, 268f)
                quadTo(606f, 268f, 586f, 288f)
                quadTo(566f, 308f, 566f, 337.5f)
                quadTo(566f, 367f, 586f, 387f)
                quadTo(606f, 407f, 635.5f, 407f)
                close()
                moveTo(551f, 875f)
                lineTo(479f, 710f)
                quadTo(553f, 681f, 608.5f, 647f)
                quadTo(664f, 613f, 726f, 558f)
                lineTo(740f, 635f)
                quadTo(744f, 655f, 738f, 674.5f)
                quadTo(732f, 694f, 718f, 708f)
                lineTo(551f, 875f)
                close()
                moveTo(162f, 642f)
                quadTo(197f, 607f, 247f, 606.5f)
                quadTo(297f, 606f, 332f, 641f)
                quadTo(367f, 676f, 367f, 726f)
                quadTo(367f, 776f, 332f, 811f)
                quadTo(306f, 837f, 251f, 854f)
                quadTo(196f, 871f, 87f, 886f)
                quadTo(102f, 777f, 119f, 722.5f)
                quadTo(136f, 668f, 162f, 642f)
                close()
            }
        }.build()
        return _RocketLaunch!!
    }

@Suppress("ObjectPropertyName")
private var _RocketLaunch: ImageVector? = null
