package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardArrowRight: ImageVector
    get() {
        if (_KeyboardArrowRight != null) {
            return _KeyboardArrowRight!!
        }
        _KeyboardArrowRight = ImageVector.Builder(
            name = "KeyboardArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(530f, 479f)
                lineTo(353f, 302f)
                quadTo(344f, 293f, 344.5f, 281f)
                quadTo(345f, 269f, 354f, 260f)
                quadTo(363f, 251f, 375.5f, 251f)
                quadTo(388f, 251f, 397f, 260f)
                lineTo(595f, 458f)
                quadTo(600f, 463f, 602f, 468f)
                quadTo(604f, 473f, 604f, 479f)
                quadTo(604f, 485f, 602f, 490f)
                quadTo(600f, 495f, 595f, 500f)
                lineTo(396f, 699f)
                quadTo(387f, 708f, 375f, 707.5f)
                quadTo(363f, 707f, 354f, 698f)
                quadTo(345f, 689f, 345f, 676.5f)
                quadTo(345f, 664f, 354f, 655f)
                lineTo(530f, 479f)
                close()
            }
        }.build()
        return _KeyboardArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowRight: ImageVector? = null
