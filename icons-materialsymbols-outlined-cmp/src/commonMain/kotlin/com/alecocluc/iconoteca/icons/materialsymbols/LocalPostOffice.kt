package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocalPostOffice: ImageVector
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
                moveTo(626f, 765f)
                lineTo(626f, 847f)
                quadTo(626f, 862f, 614f, 871f)
                quadTo(602f, 880f, 586f, 880f)
                lineTo(113f, 880f)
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
                lineTo(880f, 880f)
                lineTo(820f, 880f)
                lineTo(820f, 765f)
                lineTo(626f, 765f)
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
                moveTo(400f, 385f)
                lineTo(400f, 325f)
                lineTo(726f, 325f)
                lineTo(726f, 385f)
                lineTo(400f, 385f)
                close()
                moveTo(353f, 698f)
                lineTo(566f, 576f)
                lineTo(140f, 576f)
                lineTo(353f, 698f)
                close()
                moveTo(353f, 753f)
                lineTo(140f, 631f)
                lineTo(140f, 820f)
                lineTo(566f, 820f)
                lineTo(566f, 631f)
                lineTo(353f, 753f)
                close()
                moveTo(140f, 576f)
                lineTo(140f, 820f)
                lineTo(140f, 576f)
                close()
            }
        }.build()
        return _LocalPostOffice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPostOffice: ImageVector? = null
