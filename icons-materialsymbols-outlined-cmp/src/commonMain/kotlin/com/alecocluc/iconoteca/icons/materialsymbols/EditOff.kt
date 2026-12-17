package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EditOff: ImageVector
    get() {
        if (_EditOff != null) {
            return _EditOff!!
        }
        _EditOff = ImageVector.Builder(
            name = "EditOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(584f, 505f)
                lineTo(542f, 463f)
                lineTo(696f, 309f)
                lineTo(652f, 265f)
                lineTo(498f, 419f)
                lineTo(456f, 377f)
                lineTo(695f, 138f)
                quadTo(703f, 130f, 714f, 125.5f)
                quadTo(725f, 121f, 737f, 121f)
                quadTo(748f, 121f, 759f, 125.5f)
                quadTo(770f, 130f, 779f, 138f)
                lineTo(823f, 182f)
                quadTo(832f, 191f, 836f, 202f)
                quadTo(840f, 213f, 840f, 224f)
                quadTo(840f, 235f, 835.5f, 246.5f)
                quadTo(831f, 258f, 823f, 266f)
                lineTo(584f, 505f)
                close()
                moveTo(181f, 780f)
                lineTo(225f, 780f)
                lineTo(458f, 547f)
                lineTo(436f, 525f)
                lineTo(414f, 503f)
                lineTo(181f, 736f)
                lineTo(181f, 780f)
                close()
                moveTo(817f, 905f)
                lineTo(500f, 589f)
                lineTo(249f, 840f)
                lineTo(121f, 840f)
                lineTo(121f, 712f)
                lineTo(372f, 461f)
                lineTo(55f, 143f)
                lineTo(97f, 101f)
                lineTo(859f, 863f)
                lineTo(817f, 905f)
                close()
                moveTo(779f, 223f)
                lineTo(738f, 182f)
                lineTo(779f, 223f)
                close()
                moveTo(652f, 265f)
                lineTo(696f, 309f)
                lineTo(652f, 265f)
                close()
                moveTo(436f, 525f)
                lineTo(414f, 503f)
                lineTo(458f, 547f)
                lineTo(436f, 525f)
                close()
            }
        }.build()
        return _EditOff!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff: ImageVector? = null
