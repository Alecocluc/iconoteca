package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WidthFull: ImageVector
    get() {
        if (_WidthFull != null) {
            return _WidthFull!!
        }
        _WidthFull = ImageVector.Builder(
            name = "WidthFull",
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
                moveTo(140f, 740f)
                lineTo(210f, 740f)
                lineTo(210f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(270f, 740f)
                lineTo(690f, 740f)
                lineTo(690f, 220f)
                lineTo(270f, 220f)
                lineTo(270f, 740f)
                close()
                moveTo(750f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(750f, 220f)
                lineTo(750f, 740f)
                close()
                moveTo(270f, 220f)
                lineTo(270f, 740f)
                lineTo(270f, 220f)
                close()
            }
        }.build()
        return _WidthFull!!
    }

@Suppress("ObjectPropertyName")
private var _WidthFull: ImageVector? = null
