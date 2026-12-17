package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SplitscreenAdd: ImageVector
    get() {
        if (_SplitscreenAdd != null) {
            return _SplitscreenAdd!!
        }
        _SplitscreenAdd = ImageVector.Builder(
            name = "SplitscreenAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 840f)
                lineTo(730f, 840f)
                quadTo(717f, 840f, 708.5f, 831.5f)
                quadTo(700f, 823f, 700f, 810f)
                quadTo(700f, 797f, 708.5f, 788.5f)
                quadTo(717f, 780f, 730f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 730f)
                quadTo(780f, 717f, 788.5f, 708.5f)
                quadTo(797f, 700f, 810f, 700f)
                quadTo(823f, 700f, 831.5f, 708.5f)
                quadTo(840f, 717f, 840f, 730f)
                lineTo(840f, 780f)
                lineTo(890f, 780f)
                quadTo(903f, 780f, 911.5f, 788.5f)
                quadTo(920f, 797f, 920f, 810f)
                quadTo(920f, 823f, 911.5f, 831.5f)
                quadTo(903f, 840f, 890f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 890f)
                quadTo(840f, 903f, 831.5f, 911.5f)
                quadTo(823f, 920f, 810f, 920f)
                quadTo(797f, 920f, 788.5f, 911.5f)
                quadTo(780f, 903f, 780f, 890f)
                lineTo(780f, 840f)
                close()
                moveTo(180f, 427f)
                quadTo(156f, 427f, 138f, 409f)
                quadTo(120f, 391f, 120f, 367f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 367f)
                quadTo(840f, 391f, 822f, 409f)
                quadTo(804f, 427f, 780f, 427f)
                lineTo(180f, 427f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 592f)
                quadTo(120f, 568f, 138f, 550f)
                quadTo(156f, 532f, 180f, 532f)
                lineTo(780f, 532f)
                quadTo(804f, 532f, 822f, 550f)
                quadTo(840f, 568f, 840f, 592f)
                lineTo(840f, 625f)
                quadTo(831f, 623f, 820f, 621.5f)
                quadTo(809f, 620f, 800f, 620f)
                quadTo(725f, 620f, 672.5f, 672.5f)
                quadTo(620f, 725f, 620f, 800f)
                quadTo(620f, 811f, 621f, 821f)
                quadTo(622f, 831f, 624f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _SplitscreenAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenAdd: ImageVector? = null
