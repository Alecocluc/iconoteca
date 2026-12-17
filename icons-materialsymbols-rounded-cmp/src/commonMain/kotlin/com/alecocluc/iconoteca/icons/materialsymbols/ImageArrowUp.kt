package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ImageArrowUp: ImageVector
    get() {
        if (_ImageArrowUp != null) {
            return _ImageArrowUp!!
        }
        _ImageArrowUp = ImageVector.Builder(
            name = "ImageArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(544f, 120f)
                quadTo(557f, 120f, 565.5f, 128.5f)
                quadTo(574f, 137f, 574f, 150f)
                quadTo(574f, 163f, 565.5f, 171.5f)
                quadTo(557f, 180f, 544f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 462f)
                quadTo(780f, 449f, 788.5f, 440.5f)
                quadTo(797f, 432f, 810f, 432f)
                quadTo(823f, 432f, 831.5f, 440.5f)
                quadTo(840f, 449f, 840f, 462f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(744f, 195f)
                lineTo(691f, 248f)
                quadTo(682f, 256f, 670f, 256f)
                quadTo(658f, 256f, 649f, 247f)
                quadTo(640f, 238f, 640f, 226f)
                quadTo(640f, 214f, 649f, 205f)
                lineTo(753f, 102f)
                quadTo(758f, 97f, 763f, 95f)
                quadTo(768f, 93f, 774f, 93f)
                quadTo(780f, 93f, 785.5f, 95f)
                quadTo(791f, 97f, 796f, 102f)
                lineTo(899f, 205f)
                quadTo(908f, 214f, 908f, 226.5f)
                quadTo(908f, 239f, 899f, 248f)
                quadTo(890f, 257f, 878f, 256.5f)
                quadTo(866f, 256f, 857f, 248f)
                lineTo(804f, 195f)
                lineTo(804f, 346f)
                quadTo(804f, 359f, 795.5f, 367.5f)
                quadTo(787f, 376f, 774f, 376f)
                quadTo(761f, 376f, 752.5f, 367.5f)
                quadTo(744f, 359f, 744f, 346f)
                lineTo(744f, 195f)
                close()
                moveTo(266f, 683f)
                lineTo(695f, 683f)
                quadTo(704f, 683f, 708f, 675f)
                quadTo(712f, 667f, 707f, 659f)
                lineTo(590f, 503f)
                quadTo(585f, 497f, 578f, 497f)
                quadTo(571f, 497f, 566f, 503f)
                lineTo(446f, 658f)
                lineTo(365f, 547f)
                quadTo(360f, 541f, 353f, 541f)
                quadTo(346f, 541f, 341f, 547f)
                lineTo(255f, 659f)
                quadTo(249f, 667f, 253f, 675f)
                quadTo(257f, 683f, 266f, 683f)
                close()
            }
        }.build()
        return _ImageArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ImageArrowUp: ImageVector? = null
