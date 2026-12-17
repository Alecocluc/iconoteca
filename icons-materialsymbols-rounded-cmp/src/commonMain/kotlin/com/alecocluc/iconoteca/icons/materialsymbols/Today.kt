package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Today: ImageVector
    get() {
        if (_Today != null) {
            return _Today!!
        }
        _Today = ImageVector.Builder(
            name = "Today",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(284f, 621.82f)
                quadTo(256f, 593.63f, 256f, 552.82f)
                quadTo(256f, 512f, 284.18f, 484f)
                quadTo(312.37f, 456f, 353.18f, 456f)
                quadTo(394f, 456f, 422f, 484.18f)
                quadTo(450f, 512.37f, 450f, 553.18f)
                quadTo(450f, 594f, 421.82f, 622f)
                quadTo(393.63f, 650f, 352.82f, 650f)
                quadTo(312f, 650f, 284f, 621.82f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 200f)
                quadTo(120f, 176f, 138f, 158f)
                quadTo(156f, 140f, 180f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 112f)
                quadTo(245f, 98.4f, 254f, 89.2f)
                quadTo(263f, 80f, 277.02f, 80f)
                quadTo(291.04f, 80f, 300.52f, 89.2f)
                quadTo(310f, 98.4f, 310f, 112f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 112f)
                quadTo(650f, 98.4f, 659f, 89.2f)
                quadTo(668f, 80f, 682.02f, 80f)
                quadTo(696.04f, 80f, 705.52f, 89.2f)
                quadTo(715f, 98.4f, 715f, 112f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 820f)
                quadTo(840f, 844f, 822f, 862f)
                quadTo(804f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                close()
                moveTo(180f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
            }
        }.build()
        return _Today!!
    }

@Suppress("ObjectPropertyName")
private var _Today: ImageVector? = null
