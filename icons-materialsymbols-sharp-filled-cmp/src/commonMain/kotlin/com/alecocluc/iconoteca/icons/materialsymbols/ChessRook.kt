package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ChessRook: ImageVector
    get() {
        if (_ChessRook != null) {
            return _ChessRook!!
        }
        _ChessRook = ImageVector.Builder(
            name = "ChessRook",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 688f)
                quadTo(236f, 628f, 280f, 555f)
                quadTo(324f, 482f, 351f, 387f)
                lineTo(243f, 387f)
                lineTo(243f, 80f)
                lineTo(427f, 80f)
                lineTo(427f, 203f)
                lineTo(533f, 203f)
                lineTo(533f, 80f)
                lineTo(717f, 80f)
                lineTo(717f, 387f)
                lineTo(609f, 387f)
                quadTo(635f, 482f, 679.5f, 555f)
                quadTo(724f, 628f, 800f, 688f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
            }
        }.build()
        return _ChessRook!!
    }

@Suppress("ObjectPropertyName")
private var _ChessRook: ImageVector? = null
