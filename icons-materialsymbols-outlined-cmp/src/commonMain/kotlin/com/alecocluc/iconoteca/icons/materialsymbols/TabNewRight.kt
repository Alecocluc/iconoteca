package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TabNewRight: ImageVector
    get() {
        if (_TabNewRight != null) {
            return _TabNewRight!!
        }
        _TabNewRight = ImageVector.Builder(
            name = "TabNewRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 773f)
                lineTo(180f, 780f)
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
                lineTo(840f, 578f)
                quadTo(825.83f, 573f, 810.92f, 570.5f)
                quadTo(796f, 568f, 780f, 567f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(567f, 780f)
                quadTo(568f, 796f, 570.5f, 810.92f)
                quadTo(573f, 825.83f, 578f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(774f, 920f)
                lineTo(732f, 878f)
                lineTo(805f, 804f)
                lineTo(624f, 804f)
                lineTo(624f, 744f)
                lineTo(805f, 744f)
                lineTo(732f, 670f)
                lineTo(774f, 628f)
                lineTo(920f, 774f)
                lineTo(774f, 920f)
                close()
                moveTo(450f, 680f)
                lineTo(510f, 680f)
                lineTo(510f, 510f)
                lineTo(680f, 510f)
                lineTo(680f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 280f)
                lineTo(450f, 280f)
                lineTo(450f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 680f)
                close()
            }
        }.build()
        return _TabNewRight!!
    }

@Suppress("ObjectPropertyName")
private var _TabNewRight: ImageVector? = null
