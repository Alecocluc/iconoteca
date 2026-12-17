package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddComment: ImageVector
    get() {
        if (_AddComment != null) {
            return _AddComment!!
        }
        _AddComment = ImageVector.Builder(
            name = "AddComment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 560f)
                lineTo(510f, 560f)
                lineTo(510f, 430f)
                lineTo(640f, 430f)
                lineTo(640f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 240f)
                lineTo(450f, 240f)
                lineTo(450f, 370f)
                lineTo(320f, 370f)
                lineTo(320f, 430f)
                lineTo(450f, 430f)
                lineTo(450f, 560f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _AddComment!!
    }

@Suppress("ObjectPropertyName")
private var _AddComment: ImageVector? = null
