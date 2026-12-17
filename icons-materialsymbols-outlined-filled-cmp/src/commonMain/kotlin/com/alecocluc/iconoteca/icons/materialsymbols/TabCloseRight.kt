package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TabCloseRight: ImageVector
    get() {
        if (_TabCloseRight != null) {
            return _TabCloseRight!!
        }
        _TabCloseRight = ImageVector.Builder(
            name = "TabCloseRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                quadTo(823f, 573f, 806.5f, 570f)
                quadTo(790f, 567f, 773f, 567f)
                quadTo(738f, 567f, 707.5f, 578f)
                quadTo(677f, 589f, 651f, 609f)
                lineTo(522f, 480f)
                lineTo(636f, 366f)
                lineTo(594f, 324f)
                lineTo(480f, 438f)
                lineTo(366f, 324f)
                lineTo(324f, 366f)
                lineTo(438f, 480f)
                lineTo(324f, 594f)
                lineTo(366f, 636f)
                lineTo(480f, 522f)
                lineTo(609f, 651f)
                lineTo(588f, 698.5f)
                quadTo(567f, 746f, 567f, 780f)
                quadTo(568f, 796f, 570.5f, 811f)
                quadTo(573f, 826f, 578f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _TabCloseRight!!
    }

@Suppress("ObjectPropertyName")
private var _TabCloseRight: ImageVector? = null
