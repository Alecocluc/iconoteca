package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FrameReload: ImageVector
    get() {
        if (_FrameReload != null) {
            return _FrameReload!!
        }
        _FrameReload = ImageVector.Builder(
            name = "FrameReload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 680f)
                quadTo(407f, 680f, 352.5f, 634.5f)
                quadTo(298f, 589f, 284f, 520f)
                lineTo(346f, 520f)
                quadTo(359f, 564f, 395.5f, 592f)
                quadTo(432f, 620f, 480f, 620f)
                quadTo(538f, 620f, 579f, 579f)
                quadTo(620f, 538f, 620f, 480f)
                quadTo(620f, 422f, 579f, 381f)
                quadTo(538f, 340f, 480f, 340f)
                quadTo(451f, 340f, 426f, 350.5f)
                quadTo(401f, 361f, 382f, 380f)
                lineTo(440f, 380f)
                lineTo(440f, 440f)
                lineTo(280f, 440f)
                lineTo(280f, 280f)
                lineTo(340f, 280f)
                lineTo(340f, 337f)
                quadTo(367f, 311f, 403f, 295.5f)
                quadTo(439f, 280f, 480f, 280f)
                quadTo(563f, 280f, 621.5f, 338.5f)
                quadTo(680f, 397f, 680f, 480f)
                quadTo(680f, 563f, 621.5f, 621.5f)
                quadTo(563f, 680f, 480f, 680f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 608f)
                lineTo(180f, 608f)
                lineTo(180f, 780f)
                lineTo(352f, 780f)
                lineTo(352f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(608f, 840f)
                lineTo(608f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 608f)
                lineTo(840f, 608f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(608f, 840f)
                close()
                moveTo(120f, 352f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(352f, 120f)
                lineTo(352f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 352f)
                lineTo(120f, 352f)
                close()
                moveTo(780f, 352f)
                lineTo(780f, 180f)
                lineTo(608f, 180f)
                lineTo(608f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 352f)
                lineTo(780f, 352f)
                close()
            }
        }.build()
        return _FrameReload!!
    }

@Suppress("ObjectPropertyName")
private var _FrameReload: ImageVector? = null
