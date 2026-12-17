package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Reply: ImageVector
    get() {
        if (_Reply != null) {
            return _Reply!!
        }
        _Reply = ImageVector.Builder(
            name = "Reply",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 760f)
                lineTo(780f, 604f)
                quadTo(780f, 544f, 741f, 505f)
                quadTo(702f, 466f, 642f, 466f)
                lineTo(236f, 466f)
                lineTo(399f, 629f)
                lineTo(356f, 672f)
                lineTo(120f, 436f)
                lineTo(356f, 200f)
                lineTo(399f, 243f)
                lineTo(236f, 406f)
                lineTo(642f, 406f)
                quadTo(727f, 406f, 783.5f, 462.5f)
                quadTo(840f, 519f, 840f, 604f)
                lineTo(840f, 760f)
                lineTo(780f, 760f)
                close()
            }
        }.build()
        return _Reply!!
    }

@Suppress("ObjectPropertyName")
private var _Reply: ImageVector? = null
