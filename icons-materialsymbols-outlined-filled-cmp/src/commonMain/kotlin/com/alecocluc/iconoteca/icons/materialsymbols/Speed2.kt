package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed2: ImageVector
    get() {
        if (_Speed2 != null) {
            return _Speed2!!
        }
        _Speed2 = ImageVector.Builder(
            name = "Speed2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(542f, 620f)
                quadTo(568f, 594f, 566.5f, 558.5f)
                quadTo(565f, 523f, 536f, 504f)
                quadTo(453f, 450f, 367.5f, 392.5f)
                quadTo(282f, 335f, 200f, 280f)
                quadTo(254f, 363f, 311.5f, 448.5f)
                quadTo(369f, 534f, 424f, 616f)
                quadTo(443f, 645f, 479f, 646f)
                quadTo(515f, 647f, 542f, 620f)
                close()
                moveTo(192f, 800f)
                quadTo(174f, 800f, 158.5f, 791.5f)
                quadTo(143f, 783f, 133f, 767f)
                quadTo(107f, 720f, 93.5f, 668f)
                quadTo(80f, 616f, 80f, 561f)
                quadTo(80f, 480f, 112f, 408.5f)
                quadTo(144f, 337f, 200f, 280f)
                quadTo(255f, 223f, 329f, 191.5f)
                quadTo(403f, 160f, 482f, 160f)
                quadTo(565f, 160f, 637.5f, 191.5f)
                quadTo(710f, 223f, 764f, 278f)
                quadTo(818f, 333f, 849f, 405.5f)
                quadTo(880f, 478f, 880f, 561f)
                quadTo(880f, 616f, 866f, 667.5f)
                quadTo(852f, 719f, 826f, 767f)
                quadTo(817f, 783f, 801f, 791.5f)
                quadTo(785f, 800f, 768f, 800f)
                lineTo(192f, 800f)
                close()
            }
        }.build()
        return _Speed2!!
    }

@Suppress("ObjectPropertyName")
private var _Speed2: ImageVector? = null
