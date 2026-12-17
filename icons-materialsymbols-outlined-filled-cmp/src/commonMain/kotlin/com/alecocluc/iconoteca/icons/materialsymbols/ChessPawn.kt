package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChessPawn: ImageVector
    get() {
        if (_ChessPawn != null) {
            return _ChessPawn!!
        }
        _ChessPawn = ImageVector.Builder(
            name = "ChessPawn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 691f)
                quadTo(258f, 622f, 299f, 552.67f)
                quadTo(340f, 483.33f, 355f, 430f)
                lineTo(243f, 430f)
                lineTo(243f, 370f)
                lineTo(348f, 370f)
                quadTo(328f, 347f, 316.5f, 317.51f)
                quadTo(305f, 288.03f, 305f, 255f)
                quadTo(305f, 182.08f, 356.04f, 131.04f)
                quadTo(407.08f, 80f, 480f, 80f)
                quadTo(552f, 80f, 603.5f, 131.04f)
                quadTo(655f, 182.08f, 655f, 255f)
                quadTo(655f, 288.03f, 643.5f, 317.51f)
                quadTo(632f, 347f, 612f, 370f)
                lineTo(717f, 370f)
                lineTo(717f, 430f)
                lineTo(605f, 430f)
                quadTo(620f, 483f, 660f, 552.5f)
                quadTo(700f, 622f, 800f, 691f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
            }
        }.build()
        return _ChessPawn!!
    }

@Suppress("ObjectPropertyName")
private var _ChessPawn: ImageVector? = null
