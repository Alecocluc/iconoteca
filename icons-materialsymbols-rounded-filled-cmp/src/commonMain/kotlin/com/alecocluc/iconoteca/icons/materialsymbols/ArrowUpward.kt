package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowUpward: ImageVector
    get() {
        if (_ArrowUpward != null) {
            return _ArrowUpward!!
        }
        _ArrowUpward = ImageVector.Builder(
            name = "ArrowUpward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 274f)
                lineTo(223f, 501f)
                quadTo(214f, 510f, 202f, 510f)
                quadTo(190f, 510f, 181f, 501f)
                quadTo(172f, 492f, 172f, 480f)
                quadTo(172f, 468f, 181f, 459f)
                lineTo(459f, 181f)
                quadTo(464f, 176f, 469f, 174f)
                quadTo(474f, 172f, 480f, 172f)
                quadTo(486f, 172f, 491f, 174f)
                quadTo(496f, 176f, 501f, 181f)
                lineTo(779f, 459f)
                quadTo(788f, 468f, 788f, 480f)
                quadTo(788f, 492f, 779f, 501f)
                quadTo(770f, 510f, 758f, 510f)
                quadTo(746f, 510f, 737f, 501f)
                lineTo(510f, 274f)
                lineTo(510f, 770f)
                quadTo(510f, 783f, 501.5f, 791.5f)
                quadTo(493f, 800f, 480f, 800f)
                quadTo(467f, 800f, 458.5f, 791.5f)
                quadTo(450f, 783f, 450f, 770f)
                lineTo(450f, 274f)
                close()
            }
        }.build()
        return _ArrowUpward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpward: ImageVector? = null
