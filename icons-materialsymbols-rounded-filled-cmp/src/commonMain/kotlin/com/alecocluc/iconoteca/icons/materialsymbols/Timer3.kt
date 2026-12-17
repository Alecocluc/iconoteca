package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Timer3: ImageVector
    get() {
        if (_Timer3 != null) {
            return _Timer3!!
        }
        _Timer3 = ImageVector.Builder(
            name = "Timer3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(591f, 760f)
                lineTo(369f, 760f)
                quadTo(352f, 760f, 341f, 748.26f)
                quadTo(330f, 736.53f, 330f, 719.76f)
                quadTo(330f, 703f, 341.67f, 691.5f)
                quadTo(353.33f, 680f, 370f, 680f)
                lineTo(591f, 680f)
                lineTo(591f, 520f)
                lineTo(411f, 520f)
                quadTo(394f, 520f, 383f, 508.26f)
                quadTo(372f, 496.53f, 372f, 479.76f)
                quadTo(372f, 463f, 383.67f, 451.5f)
                quadTo(395.33f, 440f, 412f, 440f)
                lineTo(591f, 440f)
                lineTo(591f, 280f)
                lineTo(369f, 280f)
                quadTo(352f, 280f, 341f, 268.26f)
                quadTo(330f, 256.53f, 330f, 239.76f)
                quadTo(330f, 223f, 341.67f, 211.5f)
                quadTo(353.33f, 200f, 370f, 200f)
                lineTo(591f, 200f)
                quadTo(624.33f, 200f, 647.67f, 223.33f)
                quadTo(671f, 246.67f, 671f, 280f)
                lineTo(671f, 411f)
                quadTo(671f, 440f, 651.75f, 461f)
                quadTo(632.5f, 482f, 605f, 482f)
                quadTo(632.5f, 482f, 651.75f, 501.54f)
                quadTo(671f, 521.08f, 671f, 549f)
                lineTo(671f, 680f)
                quadTo(671f, 713.33f, 647.67f, 736.67f)
                quadTo(624.33f, 760f, 591f, 760f)
                close()
            }
        }.build()
        return _Timer3!!
    }

@Suppress("ObjectPropertyName")
private var _Timer3: ImageVector? = null
