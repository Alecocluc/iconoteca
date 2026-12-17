package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BrokenImage: ImageVector
    get() {
        if (_BrokenImage != null) {
            return _BrokenImage!!
        }
        _BrokenImage = ImageVector.Builder(
            name = "BrokenImage",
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
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(223f, 526f)
                lineTo(374f, 375f)
                quadTo(383f, 366f, 395f, 366f)
                quadTo(407f, 366f, 416f, 375f)
                lineTo(565f, 524f)
                lineTo(715f, 374f)
                quadTo(724f, 365f, 736f, 365f)
                quadTo(748f, 365f, 757f, 374f)
                lineTo(780f, 397f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 483f)
                lineTo(223f, 526f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 482f)
                lineTo(736f, 438f)
                lineTo(586f, 588f)
                quadTo(577f, 597f, 565f, 597f)
                quadTo(553f, 597f, 544f, 588f)
                lineTo(395f, 439f)
                lineTo(244f, 590f)
                quadTo(235f, 599f, 223f, 599f)
                quadTo(211f, 599f, 202f, 590f)
                lineTo(180f, 568f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 482f)
                lineTo(180f, 542f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _BrokenImage!!
    }

@Suppress("ObjectPropertyName")
private var _BrokenImage: ImageVector? = null
