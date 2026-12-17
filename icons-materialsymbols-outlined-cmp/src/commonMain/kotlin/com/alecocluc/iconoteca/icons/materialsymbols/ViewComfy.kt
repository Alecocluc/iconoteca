package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewComfy: ImageVector
    get() {
        if (_ViewComfy != null) {
            return _ViewComfy!!
        }
        _ViewComfy = ImageVector.Builder(
            name = "ViewComfy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(820f, 450f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 450f)
                lineTo(820f, 450f)
                close()
                moveTo(383f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 510f)
                lineTo(383f, 510f)
                lineTo(383f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(323f, 740f)
                lineTo(323f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _ViewComfy!!
    }

@Suppress("ObjectPropertyName")
private var _ViewComfy: ImageVector? = null
