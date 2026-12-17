package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChessKnight: ImageVector
    get() {
        if (_ChessKnight != null) {
            return _ChessKnight!!
        }
        _ChessKnight = ImageVector.Builder(
            name = "ChessKnight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 881f)
                lineTo(201f, 720f)
                quadTo(201f, 703f, 210f, 689f)
                quadTo(219f, 675f, 234f, 667f)
                lineTo(451f, 559f)
                lineTo(451f, 462f)
                lineTo(290f, 541f)
                quadTo(279f, 546f, 267f, 549f)
                quadTo(255f, 552f, 243f, 552f)
                quadTo(214f, 552f, 188f, 537f)
                quadTo(162f, 522f, 148f, 494f)
                quadTo(135f, 468f, 136.5f, 440f)
                quadTo(138f, 412f, 154f, 389f)
                lineTo(287f, 192f)
                lineTo(211f, 79f)
                lineTo(440f, 79f)
                quadTo(574f, 79f, 667.5f, 172f)
                quadTo(761f, 265f, 761f, 398f)
                lineTo(761f, 881f)
                lineTo(201f, 881f)
                close()
            }
        }.build()
        return _ChessKnight!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKnight: ImageVector? = null
