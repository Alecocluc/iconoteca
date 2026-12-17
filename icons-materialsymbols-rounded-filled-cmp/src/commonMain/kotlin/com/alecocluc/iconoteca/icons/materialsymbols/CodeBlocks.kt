package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CodeBlocks: ImageVector
    get() {
        if (_CodeBlocks != null) {
            return _CodeBlocks!!
        }
        _CodeBlocks = ImageVector.Builder(
            name = "CodeBlocks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 480f)
                lineTo(400f, 410f)
                quadTo(409f, 401f, 409f, 388f)
                quadTo(409f, 375f, 400f, 366f)
                quadTo(391f, 357f, 378f, 357f)
                quadTo(365f, 357f, 356f, 366f)
                lineTo(263f, 459f)
                quadTo(258f, 464f, 256f, 469f)
                quadTo(254f, 474f, 254f, 480f)
                quadTo(254f, 486f, 256f, 491f)
                quadTo(258f, 496f, 263f, 501f)
                lineTo(357f, 595f)
                quadTo(366f, 604f, 379f, 604f)
                quadTo(392f, 604f, 401f, 595f)
                quadTo(410f, 586f, 410f, 573f)
                quadTo(410f, 560f, 401f, 551f)
                lineTo(330f, 480f)
                close()
                moveTo(630f, 480f)
                lineTo(559f, 551f)
                quadTo(550f, 560f, 550f, 573f)
                quadTo(550f, 586f, 559f, 595f)
                quadTo(568f, 604f, 581f, 604f)
                quadTo(594f, 604f, 603f, 595f)
                lineTo(697f, 501f)
                quadTo(702f, 496f, 704f, 491f)
                quadTo(706f, 486f, 706f, 480f)
                quadTo(706f, 474f, 704f, 469f)
                quadTo(702f, 464f, 697f, 459f)
                lineTo(603f, 365f)
                quadTo(599f, 360f, 593f, 358f)
                quadTo(587f, 356f, 581f, 356f)
                quadTo(575f, 356f, 569.5f, 358f)
                quadTo(564f, 360f, 559f, 365f)
                quadTo(550f, 374f, 550f, 387f)
                quadTo(550f, 400f, 559f, 409f)
                lineTo(630f, 480f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _CodeBlocks!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlocks: ImageVector? = null
