package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalPostOffice: ImageVector
    get() {
        if (_LocalPostOffice != null) {
            return _LocalPostOffice!!
        }
        _LocalPostOffice = ImageVector.Builder(
            name = "LocalPostOffice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(113f, 880f)
                quadTo(99f, 880f, 89.5f, 870.5f)
                quadTo(80f, 861f, 80f, 847f)
                lineTo(80f, 549f)
                quadTo(80f, 535f, 89.5f, 525.5f)
                quadTo(99f, 516f, 113f, 516f)
                lineTo(246f, 516f)
                lineTo(246f, 310f)
                quadTo(246f, 213f, 314.5f, 146.5f)
                quadTo(383f, 80f, 480f, 80f)
                lineTo(653f, 80f)
                quadTo(748f, 80f, 814f, 147.5f)
                quadTo(880f, 215f, 880f, 310f)
                lineTo(880f, 850f)
                quadTo(880f, 863f, 871.5f, 871.5f)
                quadTo(863f, 880f, 850f, 880f)
                quadTo(837f, 880f, 828.5f, 871.5f)
                quadTo(820f, 863f, 820f, 850f)
                lineTo(820f, 765f)
                lineTo(626f, 765f)
                lineTo(626f, 847f)
                quadTo(626f, 862f, 614f, 871f)
                quadTo(602f, 880f, 586f, 880f)
                lineTo(113f, 880f)
                close()
                moveTo(353f, 698f)
                lineTo(176f, 596f)
                quadTo(164f, 589f, 152f, 596f)
                quadTo(140f, 603f, 140f, 617f)
                quadTo(140f, 624f, 143.5f, 629.5f)
                quadTo(147f, 635f, 152f, 638f)
                lineTo(338f, 744f)
                quadTo(345f, 748f, 353f, 748f)
                quadTo(361f, 748f, 368f, 744f)
                lineTo(554f, 638f)
                quadTo(559f, 635f, 562.5f, 629.5f)
                quadTo(566f, 624f, 566f, 617f)
                quadTo(566f, 603f, 554f, 596f)
                quadTo(542f, 589f, 530f, 596f)
                lineTo(353f, 698f)
                close()
                moveTo(626f, 705f)
                lineTo(820f, 705f)
                lineTo(820f, 310f)
                quadTo(820f, 240f, 771.5f, 190f)
                quadTo(723f, 140f, 653f, 140f)
                lineTo(480f, 140f)
                quadTo(408f, 140f, 357f, 189f)
                quadTo(306f, 238f, 306f, 310f)
                lineTo(306f, 516f)
                lineTo(586f, 516f)
                quadTo(602f, 516f, 614f, 525f)
                quadTo(626f, 534f, 626f, 549f)
                lineTo(626f, 705f)
                close()
                moveTo(430f, 385f)
                quadTo(417f, 385f, 408.5f, 376.5f)
                quadTo(400f, 368f, 400f, 355f)
                quadTo(400f, 342f, 408.5f, 333.5f)
                quadTo(417f, 325f, 430f, 325f)
                lineTo(696f, 325f)
                quadTo(709f, 325f, 717.5f, 333.5f)
                quadTo(726f, 342f, 726f, 355f)
                quadTo(726f, 368f, 717.5f, 376.5f)
                quadTo(709f, 385f, 696f, 385f)
                lineTo(430f, 385f)
                close()
            }
        }.build()
        return _LocalPostOffice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPostOffice: ImageVector? = null
