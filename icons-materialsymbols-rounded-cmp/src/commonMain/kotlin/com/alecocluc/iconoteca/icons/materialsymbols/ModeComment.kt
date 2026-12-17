package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ModeComment: ImageVector
    get() {
        if (_ModeComment != null) {
            return _ModeComment!!
        }
        _ModeComment = ImageVector.Builder(
            name = "ModeComment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 808f)
                quadTo(880f, 827.69f, 861.5f, 835.34f)
                quadTo(843f, 843f, 829f, 829f)
                lineTo(720f, 720f)
                lineTo(140f, 720f)
                close()
                moveTo(746f, 660f)
                lineTo(820f, 740f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                lineTo(746f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ModeComment!!
    }

@Suppress("ObjectPropertyName")
private var _ModeComment: ImageVector? = null
