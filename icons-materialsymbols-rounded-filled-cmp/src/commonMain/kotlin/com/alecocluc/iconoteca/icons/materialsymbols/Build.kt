package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Build: ImageVector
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
                moveTo(354f, 590f)
                quadTo(257f, 590f, 189f, 522.5f)
                quadTo(121f, 455f, 121f, 358f)
                quadTo(121f, 338f, 124f, 320.5f)
                quadTo(127f, 303f, 135f, 284f)
                quadTo(138f, 276f, 144f, 272f)
                quadTo(150f, 268f, 157f, 266f)
                quadTo(164f, 264f, 171f, 266f)
                quadTo(178f, 268f, 184f, 274f)
                lineTo(297f, 387f)
                lineTo(389f, 301f)
                lineTo(271f, 183f)
                quadTo(265f, 177f, 263f, 170f)
                quadTo(261f, 163f, 263f, 156f)
                quadTo(265f, 149f, 269f, 143.5f)
                quadTo(273f, 138f, 281f, 135f)
                quadTo(300f, 127f, 317f, 123.5f)
                quadTo(334f, 120f, 354f, 120f)
                quadTo(453f, 120f, 522.5f, 189.5f)
                quadTo(592f, 259f, 592f, 358f)
                quadTo(592f, 382f, 587f, 405f)
                quadTo(582f, 428f, 574f, 451f)
                lineTo(795f, 672f)
                quadTo(822f, 698f, 821.5f, 735.5f)
                quadTo(821f, 773f, 793f, 799f)
                quadTo(767f, 823f, 731.5f, 822.5f)
                quadTo(696f, 822f, 670f, 796f)
                lineTo(447f, 572f)
                quadTo(424f, 580f, 401f, 585f)
                quadTo(378f, 590f, 354f, 590f)
                close()
            }
        }.build()
        return _Build!!
    }

@Suppress("ObjectPropertyName")
private var _Build: ImageVector? = null
