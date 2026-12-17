package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ImageArrowUp: ImageVector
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
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(598f, 120f)
                quadTo(584f, 144f, 576f, 171f)
                quadTo(568f, 198f, 568f, 226f)
                quadTo(568f, 312f, 631f, 372f)
                quadTo(694f, 432f, 780f, 432f)
                quadTo(796f, 431f, 811f, 429f)
                quadTo(826f, 427f, 840f, 422f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(236f, 683f)
                lineTo(725f, 683f)
                lineTo(578f, 487f)
                lineTo(446f, 658f)
                lineTo(353f, 531f)
                lineTo(236f, 683f)
                close()
                moveTo(744f, 376f)
                lineTo(744f, 195f)
                lineTo(670f, 268f)
                lineTo(628f, 226f)
                lineTo(774f, 80f)
                lineTo(920f, 226f)
                lineTo(878f, 268f)
                lineTo(804f, 195f)
                lineTo(804f, 376f)
                lineTo(744f, 376f)
                close()
            }
        }.build()
        return _ImageArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ImageArrowUp: ImageVector? = null
