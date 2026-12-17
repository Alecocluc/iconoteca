package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Build: ImageVector
    get() {
        if (_Build != null) {
            return _Build!!
        }
        _Build = ImageVector.Builder(
            name = "Build",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(705f, 832f)
                lineTo(447f, 572f)
                quadTo(424f, 580f, 401f, 585f)
                quadTo(378f, 590f, 354f, 590f)
                quadTo(257f, 590f, 189f, 522.5f)
                quadTo(121f, 455f, 121f, 358f)
                quadTo(121f, 327f, 129f, 297.5f)
                quadTo(137f, 268f, 152f, 242f)
                lineTo(297f, 387f)
                lineTo(389f, 301f)
                lineTo(240f, 152f)
                quadTo(266f, 137f, 295f, 128.5f)
                quadTo(324f, 120f, 354f, 120f)
                quadTo(453f, 120f, 522.5f, 189.5f)
                quadTo(592f, 259f, 592f, 358f)
                quadTo(592f, 382f, 587f, 405f)
                quadTo(582f, 428f, 574f, 451f)
                lineTo(833f, 709f)
                quadTo(844f, 720f, 844f, 735.5f)
                quadTo(844f, 751f, 833f, 762f)
                lineTo(757f, 832f)
                quadTo(746f, 843f, 731f, 843f)
                quadTo(716f, 843f, 705f, 832f)
                close()
            }
        }.build()
        return _Build!!
    }

@Suppress("ObjectPropertyName")
private var _Build: ImageVector? = null
