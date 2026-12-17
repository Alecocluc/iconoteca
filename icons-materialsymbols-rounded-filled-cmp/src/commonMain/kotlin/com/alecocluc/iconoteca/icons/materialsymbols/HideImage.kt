package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HideImage: ImageVector
    get() {
        if (_HideImage != null) {
            return _HideImage!!
        }
        _HideImage = ImageVector.Builder(
            name = "HideImage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 180f)
                lineTo(840f, 655f)
                quadTo(840f, 665f, 834.5f, 672f)
                quadTo(829f, 679f, 821f, 682f)
                quadTo(813f, 685f, 804.5f, 684f)
                quadTo(796f, 683f, 789f, 676f)
                lineTo(284f, 171f)
                quadTo(277f, 164f, 276f, 155.5f)
                quadTo(275f, 147f, 278f, 139f)
                quadTo(281f, 131f, 288f, 125.5f)
                quadTo(295f, 120f, 305f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 218f)
                lineTo(78f, 176f)
                quadTo(69f, 167f, 69f, 154.5f)
                quadTo(69f, 142f, 78f, 133f)
                quadTo(87f, 124f, 99.5f, 124f)
                quadTo(112f, 124f, 121f, 133f)
                lineTo(828f, 840f)
                quadTo(837f, 849f, 837f, 861f)
                quadTo(837f, 873f, 828f, 882f)
                quadTo(819f, 891f, 806.5f, 891f)
                quadTo(794f, 891f, 785f, 882f)
                lineTo(742f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(586f, 683f)
                lineTo(496f, 593f)
                lineTo(446f, 658f)
                lineTo(365f, 547f)
                quadTo(360f, 541f, 353f, 541f)
                quadTo(346f, 541f, 341f, 547f)
                lineTo(255f, 659f)
                quadTo(249f, 667f, 253f, 675f)
                quadTo(257f, 683f, 266f, 683f)
                lineTo(586f, 683f)
                close()
            }
        }.build()
        return _HideImage!!
    }

@Suppress("ObjectPropertyName")
private var _HideImage: ImageVector? = null
