package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Timer3Select: ImageVector
    get() {
        if (_Timer3Select != null) {
            return _Timer3Select!!
        }
        _Timer3Select = ImageVector.Builder(
            name = "Timer3Select",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 760f)
                lineTo(160f, 680f)
                lineTo(421f, 680f)
                lineTo(421f, 520f)
                lineTo(162f, 520f)
                lineTo(162f, 440f)
                lineTo(421f, 440f)
                lineTo(421f, 280f)
                lineTo(160f, 280f)
                lineTo(160f, 200f)
                lineTo(421f, 200f)
                quadTo(454.33f, 200f, 477.67f, 223.33f)
                quadTo(501f, 246.67f, 501f, 280f)
                lineTo(501f, 411f)
                quadTo(501f, 440f, 481.75f, 461f)
                quadTo(462.5f, 482f, 435f, 482f)
                quadTo(462.5f, 482f, 481.75f, 501.54f)
                quadTo(501f, 521.08f, 501f, 549f)
                lineTo(501f, 680f)
                quadTo(501f, 713.33f, 477.67f, 736.67f)
                quadTo(454.33f, 760f, 421f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(600f, 760f)
                lineTo(600f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 630f)
                lineTo(642f, 630f)
                quadTo(625f, 630f, 612.5f, 617.5f)
                quadTo(600f, 605f, 600f, 588f)
                lineTo(600f, 482f)
                quadTo(600f, 465f, 612.5f, 452.5f)
                quadTo(625f, 440f, 642f, 440f)
                lineTo(840f, 440f)
                lineTo(840f, 500f)
                lineTo(660f, 500f)
                lineTo(660f, 570f)
                lineTo(798f, 570f)
                quadTo(815f, 570f, 827.5f, 582.5f)
                quadTo(840f, 595f, 840f, 612f)
                lineTo(840f, 718f)
                quadTo(840f, 735f, 827.5f, 747.5f)
                quadTo(815f, 760f, 798f, 760f)
                lineTo(600f, 760f)
                close()
            }
        }.build()
        return _Timer3Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer3Select: ImageVector? = null
