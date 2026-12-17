package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CommentBank: ImageVector
    get() {
        if (_CommentBank != null) {
            return _CommentBank!!
        }
        _CommentBank = ImageVector.Builder(
            name = "CommentBank",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(523f, 413f)
                lineTo(523f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(716f, 140f)
                lineTo(716f, 413f)
                lineTo(620f, 363f)
                lineTo(523f, 413f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 140f)
                lineTo(140f, 660f)
                lineTo(140f, 140f)
                close()
            }
        }.build()
        return _CommentBank!!
    }

@Suppress("ObjectPropertyName")
private var _CommentBank: ImageVector? = null
