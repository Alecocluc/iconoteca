package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Timer5Shutter: ImageVector
    get() {
        if (_Timer5Shutter != null) {
            return _Timer5Shutter!!
        }
        _Timer5Shutter = ImageVector.Builder(
            name = "Timer5Shutter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(591f, 760f)
                lineTo(370f, 760f)
                quadTo(353.33f, 760f, 341.67f, 748.26f)
                quadTo(330f, 736.53f, 330f, 719.76f)
                quadTo(330f, 703f, 341.67f, 691.5f)
                quadTo(353.33f, 680f, 370f, 680f)
                lineTo(591f, 680f)
                lineTo(591f, 520f)
                lineTo(370f, 520f)
                quadTo(353.33f, 520f, 341.67f, 508.33f)
                quadTo(330f, 496.67f, 330f, 480f)
                lineTo(330f, 240f)
                quadTo(330f, 223.33f, 341.67f, 211.67f)
                quadTo(353.33f, 200f, 370f, 200f)
                lineTo(631f, 200f)
                quadTo(647.67f, 200f, 659.33f, 211.74f)
                quadTo(671f, 223.47f, 671f, 240.24f)
                quadTo(671f, 257f, 659.33f, 268.5f)
                quadTo(647.67f, 280f, 631f, 280f)
                lineTo(410f, 280f)
                lineTo(410f, 440f)
                lineTo(611f, 440f)
                quadTo(636.33f, 440f, 653.67f, 457.33f)
                quadTo(671f, 474.67f, 671f, 500f)
                lineTo(671f, 680f)
                quadTo(671f, 713.33f, 647.67f, 736.67f)
                quadTo(624.33f, 760f, 591f, 760f)
                close()
            }
        }.build()
        return _Timer5Shutter!!
    }

@Suppress("ObjectPropertyName")
private var _Timer5Shutter: ImageVector? = null
