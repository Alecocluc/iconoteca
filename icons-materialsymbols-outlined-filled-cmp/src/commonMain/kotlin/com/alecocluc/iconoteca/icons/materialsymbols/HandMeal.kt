package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HandMeal: ImageVector
    get() {
        if (_HandMeal != null) {
            return _HandMeal!!
        }
        _HandMeal = ImageVector.Builder(
            name = "HandMeal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 451f)
                lineTo(40f, 391f)
                lineTo(133f, 391f)
                quadTo(162f, 282f, 248.5f, 208f)
                quadTo(335f, 134f, 450f, 124f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 124f)
                quadTo(625f, 134f, 711.5f, 208f)
                quadTo(798f, 282f, 827f, 391f)
                lineTo(920f, 391f)
                lineTo(920f, 451f)
                lineTo(40f, 451f)
                close()
                moveTo(310f, 840f)
                lineTo(310f, 511f)
                lineTo(628f, 511f)
                quadTo(643f, 511f, 653f, 519.5f)
                quadTo(663f, 528f, 667f, 539f)
                quadTo(672f, 550f, 668.5f, 563f)
                quadTo(665f, 576f, 654f, 585f)
                lineTo(597f, 632f)
                lineTo(430f, 632f)
                lineTo(430f, 692f)
                lineTo(621f, 692f)
                lineTo(727f, 603f)
                quadTo(745f, 589f, 766.5f, 582.5f)
                quadTo(788f, 576f, 809f, 578f)
                quadTo(831f, 580f, 851.5f, 589.5f)
                quadTo(872f, 599f, 889f, 616f)
                lineTo(676f, 804f)
                quadTo(655f, 823f, 629f, 831.5f)
                quadTo(603f, 840f, 575f, 840f)
                lineTo(310f, 840f)
                close()
                moveTo(110f, 881f)
                quadTo(97f, 881f, 88.5f, 872.5f)
                quadTo(80f, 864f, 80f, 851f)
                lineTo(80f, 541f)
                quadTo(80f, 529f, 88.5f, 520f)
                quadTo(97f, 511f, 110f, 511f)
                lineTo(250f, 511f)
                lineTo(250f, 851f)
                quadTo(250f, 864f, 241f, 872.5f)
                quadTo(232f, 881f, 220f, 881f)
                lineTo(110f, 881f)
                close()
            }
        }.build()
        return _HandMeal!!
    }

@Suppress("ObjectPropertyName")
private var _HandMeal: ImageVector? = null
