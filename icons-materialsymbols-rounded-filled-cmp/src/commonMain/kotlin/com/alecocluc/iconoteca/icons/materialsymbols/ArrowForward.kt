package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowForward: ImageVector
    get() {
        if (_ArrowForward != null) {
            return _ArrowForward!!
        }
        _ArrowForward = ImageVector.Builder(
            name = "ArrowForward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(686f, 510f)
                lineTo(190f, 510f)
                quadTo(177f, 510f, 168.5f, 501.5f)
                quadTo(160f, 493f, 160f, 480f)
                quadTo(160f, 467f, 168.5f, 458.5f)
                quadTo(177f, 450f, 190f, 450f)
                lineTo(686f, 450f)
                lineTo(459f, 223f)
                quadTo(450f, 214f, 450f, 202f)
                quadTo(450f, 190f, 459f, 181f)
                quadTo(468f, 172f, 480f, 172f)
                quadTo(492f, 172f, 501f, 181f)
                lineTo(779f, 459f)
                quadTo(784f, 464f, 786f, 469f)
                quadTo(788f, 474f, 788f, 480f)
                quadTo(788f, 486f, 786f, 491f)
                quadTo(784f, 496f, 779f, 501f)
                lineTo(501f, 779f)
                quadTo(492f, 788f, 480f, 788f)
                quadTo(468f, 788f, 459f, 779f)
                quadTo(450f, 770f, 450f, 758f)
                quadTo(450f, 746f, 459f, 737f)
                lineTo(686f, 510f)
                close()
            }
        }.build()
        return _ArrowForward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForward: ImageVector? = null
