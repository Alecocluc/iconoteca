package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CollapseAll: ImageVector
    get() {
        if (_CollapseAll != null) {
            return _CollapseAll!!
        }
        _CollapseAll = ImageVector.Builder(
            name = "CollapseAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 685f)
                lineTo(311f, 854f)
                quadTo(302f, 863f, 290f, 863f)
                quadTo(278f, 863f, 269f, 854f)
                quadTo(260f, 845f, 260f, 833f)
                quadTo(260f, 821f, 269f, 812f)
                lineTo(438f, 643f)
                quadTo(455f, 626f, 480f, 626f)
                quadTo(505f, 626f, 522f, 643f)
                lineTo(691f, 812f)
                quadTo(700f, 821f, 700f, 833f)
                quadTo(700f, 845f, 691f, 854f)
                quadTo(682f, 863f, 670f, 863f)
                quadTo(658f, 863f, 649f, 854f)
                lineTo(480f, 685f)
                close()
                moveTo(480f, 274f)
                lineTo(649f, 105f)
                quadTo(658f, 96f, 670f, 96f)
                quadTo(682f, 96f, 691f, 105f)
                quadTo(700f, 114f, 700f, 126f)
                quadTo(700f, 138f, 691f, 147f)
                lineTo(522f, 316f)
                quadTo(505f, 333f, 480f, 333f)
                quadTo(455f, 333f, 438f, 316f)
                lineTo(269f, 147f)
                quadTo(260f, 138f, 260f, 126f)
                quadTo(260f, 114f, 269f, 105f)
                quadTo(278f, 96f, 290f, 96f)
                quadTo(302f, 96f, 311f, 105f)
                lineTo(480f, 274f)
                close()
            }
        }.build()
        return _CollapseAll!!
    }

@Suppress("ObjectPropertyName")
private var _CollapseAll: ImageVector? = null
