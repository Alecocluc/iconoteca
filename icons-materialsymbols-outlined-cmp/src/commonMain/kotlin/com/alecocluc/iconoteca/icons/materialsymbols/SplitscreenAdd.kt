package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SplitscreenAdd: ImageVector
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
                moveTo(180f, 780f)
                lineTo(180f, 592f)
                lineTo(180f, 625f)
                lineTo(180f, 620f)
                lineTo(180f, 780f)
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
                lineTo(180f, 592f)
                lineTo(180f, 780f)
                lineTo(620f, 780f)
                lineTo(620f, 840f)
                lineTo(180f, 840f)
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
                moveTo(180f, 367f)
                lineTo(780f, 367f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 367f)
                close()
                moveTo(180f, 367f)
                lineTo(180f, 180f)
                lineTo(180f, 367f)
                close()
                moveTo(780f, 920f)
                lineTo(780f, 840f)
                lineTo(700f, 840f)
                lineTo(700f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 920f)
                lineTo(780f, 920f)
                close()
            }
        }.build()
        return _SplitscreenAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenAdd: ImageVector? = null
