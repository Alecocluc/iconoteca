package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OutputCircle: ImageVector
    get() {
        if (_OutputCircle != null) {
            return _OutputCircle!!
        }
        _OutputCircle = ImageVector.Builder(
            name = "OutputCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 766f)
                lineTo(603f, 674f)
                quadTo(612f, 666f, 624.5f, 666f)
                quadTo(637f, 666f, 645f, 674f)
                quadTo(654f, 683f, 654f, 695f)
                quadTo(654f, 707f, 645f, 716f)
                lineTo(501f, 860f)
                quadTo(492f, 869f, 480f, 869f)
                quadTo(468f, 869f, 459f, 860f)
                lineTo(315f, 716f)
                quadTo(306f, 707f, 306f, 695f)
                quadTo(306f, 683f, 315f, 674f)
                quadTo(324f, 665f, 336f, 665f)
                quadTo(348f, 665f, 357f, 674f)
                lineTo(450f, 766f)
                lineTo(450f, 360f)
                quadTo(450f, 347f, 458.5f, 338.5f)
                quadTo(467f, 330f, 480f, 330f)
                quadTo(493f, 330f, 501.5f, 338.5f)
                quadTo(510f, 347f, 510f, 360f)
                lineTo(510f, 766f)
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
        return _OutputCircle!!
    }

@Suppress("ObjectPropertyName")
private var _OutputCircle: ImageVector? = null
