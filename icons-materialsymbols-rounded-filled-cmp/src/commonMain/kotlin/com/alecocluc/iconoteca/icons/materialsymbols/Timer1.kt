package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Timer1: ImageVector
    get() {
        if (_Timer1 != null) {
            return _Timer1!!
        }
        _Timer1 = ImageVector.Builder(
            name = "Timer1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(531.5f, 748.33f)
                quadTo(520f, 736.67f, 520f, 720f)
                lineTo(520f, 280f)
                lineTo(360f, 280f)
                quadTo(343.33f, 280f, 331.67f, 268.26f)
                quadTo(320f, 256.53f, 320f, 239.76f)
                quadTo(320f, 223f, 331.67f, 211.5f)
                quadTo(343.33f, 200f, 360f, 200f)
                lineTo(540f, 200f)
                quadTo(564.75f, 200f, 582.38f, 217.62f)
                quadTo(600f, 235.25f, 600f, 260f)
                lineTo(600f, 720f)
                quadTo(600f, 736.67f, 588.26f, 748.33f)
                quadTo(576.53f, 760f, 559.76f, 760f)
                quadTo(543f, 760f, 531.5f, 748.33f)
                close()
            }
        }.build()
        return _Timer1!!
    }

@Suppress("ObjectPropertyName")
private var _Timer1: ImageVector? = null
