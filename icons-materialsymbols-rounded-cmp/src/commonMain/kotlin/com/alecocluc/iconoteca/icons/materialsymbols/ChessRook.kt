package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChessRook: ImageVector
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
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 714f)
                quadTo(160f, 701.4f, 165.44f, 690.28f)
                quadTo(170.89f, 679.16f, 181f, 671f)
                quadTo(247f, 614f, 286.5f, 544.5f)
                quadTo(326f, 475f, 351f, 387f)
                lineTo(303f, 387f)
                quadTo(279f, 387f, 261f, 369f)
                quadTo(243f, 351f, 243f, 327f)
                lineTo(243f, 110f)
                quadTo(243f, 97.25f, 251.63f, 88.62f)
                quadTo(260.25f, 80f, 273f, 80f)
                lineTo(397f, 80f)
                quadTo(409.75f, 80f, 418.38f, 88.62f)
                quadTo(427f, 97.25f, 427f, 110f)
                lineTo(427f, 203f)
                lineTo(533f, 203f)
                lineTo(533f, 110f)
                quadTo(533f, 97.25f, 541.63f, 88.62f)
                quadTo(550.25f, 80f, 563f, 80f)
                lineTo(687f, 80f)
                quadTo(699.75f, 80f, 708.38f, 88.62f)
                quadTo(717f, 97.25f, 717f, 110f)
                lineTo(717f, 327f)
                quadTo(717f, 351f, 699f, 369f)
                quadTo(681f, 387f, 657f, 387f)
                lineTo(609f, 387f)
                quadTo(634f, 475f, 673.5f, 544.5f)
                quadTo(713f, 614f, 779f, 671f)
                quadTo(789.11f, 678.86f, 794.56f, 689.93f)
                quadTo(800f, 701f, 800f, 714f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 719f)
                quadTo(653f, 640f, 608.5f, 547.5f)
                quadTo(564f, 455f, 547f, 387f)
                lineTo(412f, 387f)
                quadTo(395f, 455f, 350.5f, 547.5f)
                quadTo(306f, 640f, 220f, 719f)
                lineTo(220f, 820f)
                close()
                moveTo(303f, 327f)
                lineTo(657f, 327f)
                lineTo(657f, 140f)
                lineTo(593f, 140f)
                lineTo(593f, 263f)
                lineTo(367f, 263f)
                lineTo(367f, 140f)
                lineTo(303f, 140f)
                lineTo(303f, 327f)
                close()
                moveTo(303f, 327f)
                lineTo(657f, 327f)
                lineTo(303f, 327f)
                close()
                moveTo(480f, 820f)
                close()
            }
        }.build()
        return _ChessRook!!
    }

@Suppress("ObjectPropertyName")
private var _ChessRook: ImageVector? = null
