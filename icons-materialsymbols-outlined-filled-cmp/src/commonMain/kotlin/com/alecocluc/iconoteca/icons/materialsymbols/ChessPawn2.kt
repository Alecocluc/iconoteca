package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChessPawn2: ImageVector
    get() {
        if (_ChessPawn2 != null) {
            return _ChessPawn2!!
        }
        _ChessPawn2 = ImageVector.Builder(
            name = "ChessPawn2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                quadTo(163f, 784f, 218.5f, 707.5f)
                quadTo(274f, 631f, 363f, 596f)
                quadTo(326f, 568f, 305f, 527f)
                quadTo(284f, 486f, 284f, 440f)
                quadTo(284f, 383f, 313f, 336f)
                quadTo(342f, 289f, 393f, 264f)
                quadTo(380f, 249f, 373.5f, 230.5f)
                quadTo(367f, 212f, 367f, 192f)
                quadTo(367f, 145f, 400f, 112f)
                quadTo(433f, 79f, 480f, 79f)
                quadTo(527f, 79f, 560f, 112f)
                quadTo(593f, 145f, 593f, 192f)
                quadTo(593f, 212f, 587f, 230.5f)
                quadTo(581f, 249f, 568f, 264f)
                quadTo(619f, 289f, 647.5f, 336f)
                quadTo(676f, 383f, 676f, 440f)
                quadTo(676f, 486f, 655f, 527f)
                quadTo(634f, 568f, 597f, 596f)
                quadTo(686f, 631f, 741.5f, 707.5f)
                quadTo(797f, 784f, 800f, 880f)
                lineTo(160f, 880f)
                close()
            }
        }.build()
        return _ChessPawn2!!
    }

@Suppress("ObjectPropertyName")
private var _ChessPawn2: ImageVector? = null
