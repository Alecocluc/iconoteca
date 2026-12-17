package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewComfyAlt: ImageVector
    get() {
        if (_ViewComfyAlt != null) {
            return _ViewComfyAlt!!
        }
        _ViewComfyAlt = ImageVector.Builder(
            name = "ViewComfyAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 400f)
                lineTo(80f, 80f)
                lineTo(400f, 80f)
                lineTo(400f, 400f)
                lineTo(80f, 400f)
                close()
                moveTo(140f, 340f)
                lineTo(340f, 340f)
                lineTo(340f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 340f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 560f)
                lineTo(400f, 560f)
                lineTo(400f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(340f, 820f)
                lineTo(340f, 620f)
                lineTo(140f, 620f)
                lineTo(140f, 820f)
                close()
                moveTo(560f, 400f)
                lineTo(560f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 400f)
                lineTo(560f, 400f)
                close()
                moveTo(620f, 340f)
                lineTo(820f, 340f)
                lineTo(820f, 140f)
                lineTo(620f, 140f)
                lineTo(620f, 340f)
                close()
                moveTo(560f, 880f)
                lineTo(560f, 560f)
                lineTo(880f, 560f)
                lineTo(880f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(620f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 620f)
                lineTo(620f, 620f)
                lineTo(620f, 820f)
                close()
                moveTo(340f, 340f)
                close()
                moveTo(340f, 620f)
                close()
                moveTo(620f, 340f)
                close()
                moveTo(620f, 620f)
                close()
            }
        }.build()
        return _ViewComfyAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ViewComfyAlt: ImageVector? = null
