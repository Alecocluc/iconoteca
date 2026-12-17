package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Highlight: ImageVector
    get() {
        if (_Highlight != null) {
            return _Highlight!!
        }
        _Highlight = ImageVector.Builder(
            name = "Highlight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225f, 305f)
                lineTo(140f, 221f)
                lineTo(183f, 178f)
                lineTo(267f, 263f)
                lineTo(225f, 305f)
                close()
                moveTo(450f, 200f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 200f)
                lineTo(450f, 200f)
                close()
                moveTo(735f, 307f)
                lineTo(692f, 264f)
                lineTo(778f, 180f)
                lineTo(820f, 222f)
                lineTo(735f, 307f)
                close()
                moveTo(360f, 880f)
                lineTo(360f, 680f)
                lineTo(240f, 560f)
                lineTo(240f, 360f)
                lineTo(720f, 360f)
                lineTo(720f, 560f)
                lineTo(600f, 680f)
                lineTo(600f, 880f)
                lineTo(360f, 880f)
                close()
                moveTo(420f, 820f)
                lineTo(540f, 820f)
                lineTo(540f, 655f)
                lineTo(660f, 535f)
                lineTo(660f, 420f)
                lineTo(300f, 420f)
                lineTo(300f, 535f)
                lineTo(420f, 655f)
                lineTo(420f, 820f)
                close()
                moveTo(480f, 620f)
                close()
            }
        }.build()
        return _Highlight!!
    }

@Suppress("ObjectPropertyName")
private var _Highlight: ImageVector? = null
