package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Timer2: ImageVector
    get() {
        if (_Timer2 != null) {
            return _Timer2!!
        }
        _Timer2 = ImageVector.Builder(
            name = "Timer2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 200f)
                lineTo(580f, 200f)
                quadTo(616f, 200f, 643f, 227f)
                quadTo(670f, 254f, 670f, 290f)
                lineTo(670f, 430f)
                quadTo(670f, 466f, 643f, 493f)
                quadTo(616f, 520f, 580f, 520f)
                lineTo(410f, 520f)
                lineTo(410f, 680f)
                lineTo(630f, 680f)
                quadTo(646.67f, 680f, 658.33f, 691.74f)
                quadTo(670f, 703.47f, 670f, 720.24f)
                quadTo(670f, 737f, 658.33f, 748.5f)
                quadTo(646.67f, 760f, 630f, 760f)
                lineTo(370f, 760f)
                quadTo(353.33f, 760f, 341.67f, 748.33f)
                quadTo(330f, 736.67f, 330f, 720f)
                lineTo(330f, 530f)
                quadTo(330f, 494f, 357f, 467f)
                quadTo(384f, 440f, 420f, 440f)
                lineTo(590f, 440f)
                lineTo(590f, 280f)
                lineTo(370f, 280f)
                quadTo(353.33f, 280f, 341.67f, 268.26f)
                quadTo(330f, 256.53f, 330f, 239.76f)
                quadTo(330f, 223f, 341.67f, 211.5f)
                quadTo(353.33f, 200f, 370f, 200f)
                close()
            }
        }.build()
        return _Timer2!!
    }

@Suppress("ObjectPropertyName")
private var _Timer2: ImageVector? = null
