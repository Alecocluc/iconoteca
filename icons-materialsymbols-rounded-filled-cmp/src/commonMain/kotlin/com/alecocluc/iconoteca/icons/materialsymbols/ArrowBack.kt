package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowBack: ImageVector
    get() {
        if (_ArrowBack != null) {
            return _ArrowBack!!
        }
        _ArrowBack = ImageVector.Builder(
            name = "ArrowBack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 510f)
                lineTo(501f, 737f)
                quadTo(510f, 746f, 510f, 758f)
                quadTo(510f, 770f, 501f, 779f)
                quadTo(492f, 788f, 480f, 788f)
                quadTo(468f, 788f, 459f, 779f)
                lineTo(181f, 501f)
                quadTo(176f, 496f, 174f, 491f)
                quadTo(172f, 486f, 172f, 480f)
                quadTo(172f, 474f, 174f, 469f)
                quadTo(176f, 464f, 181f, 459f)
                lineTo(459f, 181f)
                quadTo(468f, 172f, 480f, 172f)
                quadTo(492f, 172f, 501f, 181f)
                quadTo(510f, 190f, 510f, 202f)
                quadTo(510f, 214f, 501f, 223f)
                lineTo(274f, 450f)
                lineTo(770f, 450f)
                quadTo(783f, 450f, 791.5f, 458.5f)
                quadTo(800f, 467f, 800f, 480f)
                quadTo(800f, 493f, 791.5f, 501.5f)
                quadTo(783f, 510f, 770f, 510f)
                lineTo(274f, 510f)
                close()
            }
        }.build()
        return _ArrowBack!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBack: ImageVector? = null
