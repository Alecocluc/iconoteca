package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ButtonsAlt: ImageVector
    get() {
        if (_ButtonsAlt != null) {
            return _ButtonsAlt!!
        }
        _ButtonsAlt = ImageVector.Builder(
            name = "ButtonsAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
                moveTo(287f, 600f)
                lineTo(336f, 600f)
                lineTo(336f, 505f)
                lineTo(431f, 505f)
                lineTo(431f, 455f)
                lineTo(336f, 455f)
                lineTo(336f, 360f)
                lineTo(287f, 360f)
                lineTo(287f, 455f)
                lineTo(192f, 455f)
                lineTo(192f, 505f)
                lineTo(287f, 505f)
                lineTo(287f, 600f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ButtonsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ButtonsAlt: ImageVector? = null
