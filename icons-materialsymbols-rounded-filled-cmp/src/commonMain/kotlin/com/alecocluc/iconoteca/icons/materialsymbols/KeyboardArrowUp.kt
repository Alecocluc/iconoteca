package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardArrowUp: ImageVector
    get() {
        if (_KeyboardArrowUp != null) {
            return _KeyboardArrowUp!!
        }
        _KeyboardArrowUp = ImageVector.Builder(
            name = "KeyboardArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 406f)
                lineTo(304f, 582f)
                quadTo(295f, 591f, 283f, 590.5f)
                quadTo(271f, 590f, 262f, 581f)
                quadTo(253f, 572f, 253f, 559.5f)
                quadTo(253f, 547f, 262f, 538f)
                lineTo(459f, 341f)
                quadTo(468f, 332f, 480f, 332f)
                quadTo(492f, 332f, 501f, 341f)
                lineTo(699f, 539f)
                quadTo(708f, 548f, 708f, 560f)
                quadTo(708f, 572f, 699f, 581f)
                quadTo(690f, 590f, 677.5f, 590f)
                quadTo(665f, 590f, 656f, 581f)
                lineTo(480f, 406f)
                close()
            }
        }.build()
        return _KeyboardArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowUp: ImageVector? = null
