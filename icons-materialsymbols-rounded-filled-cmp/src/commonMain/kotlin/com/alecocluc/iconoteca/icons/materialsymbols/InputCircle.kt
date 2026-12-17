package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InputCircle: ImageVector
    get() {
        if (_InputCircle != null) {
            return _InputCircle!!
        }
        _InputCircle = ImageVector.Builder(
            name = "InputCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 445f)
                lineTo(450f, 851f)
                quadTo(450f, 864f, 458.5f, 872.5f)
                quadTo(467f, 881f, 480f, 881f)
                quadTo(493f, 881f, 501.5f, 872.5f)
                quadTo(510f, 864f, 510f, 851f)
                lineTo(510f, 445f)
                lineTo(603f, 537f)
                quadTo(612f, 545f, 624f, 545.5f)
                quadTo(636f, 546f, 645f, 537f)
                quadTo(654f, 528f, 654f, 516f)
                quadTo(654f, 504f, 645f, 495f)
                lineTo(501f, 351f)
                quadTo(492f, 342f, 480f, 342f)
                quadTo(468f, 342f, 459f, 351f)
                lineTo(315f, 495f)
                quadTo(306f, 504f, 306f, 516f)
                quadTo(306f, 528f, 315f, 537f)
                quadTo(324f, 546f, 336f, 546f)
                quadTo(348f, 546f, 357f, 537f)
                lineTo(450f, 445f)
                close()
                moveTo(239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 520f, 148.5f, 558.5f)
                quadTo(157f, 597f, 175f, 632f)
                quadTo(181f, 644f, 179.5f, 657f)
                quadTo(178f, 670f, 168f, 679f)
                quadTo(159f, 687f, 147.5f, 686f)
                quadTo(136f, 685f, 130f, 674f)
                quadTo(105f, 629f, 92.5f, 580f)
                quadTo(80f, 531f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 531f, 867.5f, 580f)
                quadTo(855f, 629f, 830f, 674f)
                quadTo(824f, 685f, 812.5f, 686f)
                quadTo(801f, 687f, 792f, 679f)
                quadTo(782f, 670f, 780.5f, 657f)
                quadTo(779f, 644f, 785f, 632f)
                quadTo(802f, 597f, 811f, 558.5f)
                quadTo(820f, 520f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                close()
            }
        }.build()
        return _InputCircle!!
    }

@Suppress("ObjectPropertyName")
private var _InputCircle: ImageVector? = null
