package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowDownward: ImageVector
    get() {
        if (_ArrowDownward != null) {
            return _ArrowDownward!!
        }
        _ArrowDownward = ImageVector.Builder(
            name = "ArrowDownward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 686f)
                lineTo(450f, 190f)
                quadTo(450f, 177f, 458.5f, 168.5f)
                quadTo(467f, 160f, 480f, 160f)
                quadTo(493f, 160f, 501.5f, 168.5f)
                quadTo(510f, 177f, 510f, 190f)
                lineTo(510f, 686f)
                lineTo(737f, 459f)
                quadTo(746f, 450f, 758f, 450f)
                quadTo(770f, 450f, 779f, 459f)
                quadTo(788f, 468f, 788f, 480f)
                quadTo(788f, 492f, 779f, 501f)
                lineTo(501f, 779f)
                quadTo(496f, 784f, 491f, 786f)
                quadTo(486f, 788f, 480f, 788f)
                quadTo(474f, 788f, 469f, 786f)
                quadTo(464f, 784f, 459f, 779f)
                lineTo(181f, 501f)
                quadTo(172f, 492f, 172f, 480f)
                quadTo(172f, 468f, 181f, 459f)
                quadTo(190f, 450f, 202f, 450f)
                quadTo(214f, 450f, 223f, 459f)
                lineTo(450f, 686f)
                close()
            }
        }.build()
        return _ArrowDownward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownward: ImageVector? = null
