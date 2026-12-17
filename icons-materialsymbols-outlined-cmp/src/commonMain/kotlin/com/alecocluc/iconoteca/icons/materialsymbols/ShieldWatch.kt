package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldWatch: ImageVector
    get() {
        if (_ShieldWatch != null) {
            return _ShieldWatch!!
        }
        _ShieldWatch = ImageVector.Builder(
            name = "ShieldWatch",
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
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 360f)
                lineTo(740f, 360f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                quadTo(497f, 811f, 513f, 803.5f)
                quadTo(529f, 796f, 545f, 787f)
                quadTo(554f, 800f, 565f, 811f)
                quadTo(576f, 822f, 589f, 832f)
                quadTo(563f, 848f, 536f, 859.5f)
                quadTo(509f, 871f, 480f, 879f)
                close()
                moveTo(658f, 880f)
                lineTo(641f, 795f)
                quadTo(603f, 772f, 581.5f, 733.5f)
                quadTo(560f, 695f, 560f, 650f)
                quadTo(560f, 605f, 581.5f, 566.5f)
                quadTo(603f, 528f, 641f, 505f)
                lineTo(658f, 420f)
                lineTo(802f, 420f)
                lineTo(819f, 505f)
                quadTo(857f, 528f, 878.5f, 566.5f)
                quadTo(900f, 605f, 900f, 650f)
                quadTo(900f, 695f, 878.5f, 733.5f)
                quadTo(857f, 772f, 819f, 795f)
                lineTo(802f, 880f)
                lineTo(658f, 880f)
                close()
                moveTo(808f, 728f)
                quadTo(840f, 696f, 840f, 650f)
                quadTo(840f, 604f, 808f, 572f)
                quadTo(776f, 540f, 730f, 540f)
                quadTo(684f, 540f, 652f, 572f)
                quadTo(620f, 604f, 620f, 650f)
                quadTo(620f, 696f, 652f, 728f)
                quadTo(684f, 760f, 730f, 760f)
                quadTo(776f, 760f, 808f, 728f)
                close()
            }
        }.build()
        return _ShieldWatch!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWatch: ImageVector? = null
