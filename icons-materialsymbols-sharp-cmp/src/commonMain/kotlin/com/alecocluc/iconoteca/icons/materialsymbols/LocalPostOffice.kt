package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LocalPostOffice: ImageVector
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
                lineTo(626f, 880f)
                lineTo(80f, 880f)
                lineTo(80f, 516f)
                lineTo(246f, 516f)
                lineTo(246f, 310f)
                quadTo(246f, 213f, 314.25f, 146.5f)
                quadTo(382.5f, 80f, 480f, 80f)
                lineTo(653f, 80f)
                quadTo(747.58f, 80f, 813.79f, 147.5f)
                quadTo(880f, 215f, 880f, 310f)
                lineTo(880f, 880f)
                lineTo(820f, 880f)
                lineTo(820f, 765f)
                lineTo(626f, 765f)
                close()
                moveTo(626f, 705f)
                lineTo(820f, 705f)
                lineTo(820f, 310f)
                quadTo(820f, 239.87f, 771.5f, 189.94f)
                quadTo(723f, 140f, 653f, 140f)
                lineTo(479.5f, 140f)
                quadTo(407.93f, 140f, 356.97f, 189f)
                quadTo(306f, 238f, 306f, 310f)
                lineTo(306f, 516f)
                lineTo(626f, 516f)
                lineTo(626f, 705f)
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
                moveTo(400f, 385f)
                lineTo(400f, 325f)
                lineTo(726f, 325f)
                lineTo(726f, 385f)
                lineTo(400f, 385f)
                close()
            }
        }.build()
        return _LocalPostOffice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPostOffice: ImageVector? = null
