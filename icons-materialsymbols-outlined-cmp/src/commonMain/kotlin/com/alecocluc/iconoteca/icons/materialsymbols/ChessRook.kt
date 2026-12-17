package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChessRook: ImageVector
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
                lineTo(303f, 387f)
                quadTo(279f, 387f, 261f, 369f)
                quadTo(243f, 351f, 243f, 327f)
                lineTo(243f, 80f)
                lineTo(427f, 80f)
                lineTo(427f, 203f)
                lineTo(533f, 203f)
                lineTo(533f, 80f)
                lineTo(717f, 80f)
                lineTo(717f, 327f)
                quadTo(717f, 351f, 699f, 369f)
                quadTo(681f, 387f, 657f, 387f)
                lineTo(609f, 387f)
                quadTo(635f, 482f, 679.5f, 555f)
                quadTo(724f, 628f, 800f, 688f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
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
                moveTo(480f, 820f)
                close()
                moveTo(303f, 327f)
                lineTo(657f, 327f)
                lineTo(303f, 327f)
                close()
            }
        }.build()
        return _ChessRook!!
    }

@Suppress("ObjectPropertyName")
private var _ChessRook: ImageVector? = null
