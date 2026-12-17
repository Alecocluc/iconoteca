package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChessRook: ImageVector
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
                moveTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 714f)
                quadTo(160f, 701f, 165.5f, 690f)
                quadTo(171f, 679f, 181f, 671f)
                quadTo(247f, 614f, 286.5f, 544.5f)
                quadTo(326f, 475f, 351f, 387f)
                lineTo(303f, 387f)
                quadTo(279f, 387f, 261f, 369f)
                quadTo(243f, 351f, 243f, 327f)
                lineTo(243f, 110f)
                quadTo(243f, 97f, 251.5f, 88.5f)
                quadTo(260f, 80f, 273f, 80f)
                lineTo(397f, 80f)
                quadTo(410f, 80f, 418.5f, 88.5f)
                quadTo(427f, 97f, 427f, 110f)
                lineTo(427f, 203f)
                lineTo(533f, 203f)
                lineTo(533f, 110f)
                quadTo(533f, 97f, 541.5f, 88.5f)
                quadTo(550f, 80f, 563f, 80f)
                lineTo(687f, 80f)
                quadTo(700f, 80f, 708.5f, 88.5f)
                quadTo(717f, 97f, 717f, 110f)
                lineTo(717f, 327f)
                quadTo(717f, 351f, 699f, 369f)
                quadTo(681f, 387f, 657f, 387f)
                lineTo(609f, 387f)
                quadTo(634f, 475f, 673.5f, 544.5f)
                quadTo(713f, 614f, 779f, 671f)
                quadTo(789f, 679f, 794.5f, 690f)
                quadTo(800f, 701f, 800f, 714f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
            }
        }.build()
        return _ChessRook!!
    }

@Suppress("ObjectPropertyName")
private var _ChessRook: ImageVector? = null
