package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SettopComponent: ImageVector
    get() {
        if (_SettopComponent != null) {
            return _SettopComponent!!
        }
        _SettopComponent = ImageVector.Builder(
            name = "SettopComponent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 680f)
                lineTo(80f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 680f)
                lineTo(80f, 680f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                close()
                moveTo(220f, 510f)
                lineTo(440f, 510f)
                lineTo(440f, 450f)
                lineTo(220f, 450f)
                lineTo(220f, 510f)
                close()
                moveTo(560f, 510f)
                lineTo(620f, 510f)
                lineTo(620f, 450f)
                lineTo(560f, 450f)
                lineTo(560f, 510f)
                close()
                moveTo(680f, 510f)
                lineTo(740f, 510f)
                lineTo(740f, 450f)
                lineTo(680f, 450f)
                lineTo(680f, 510f)
                close()
                moveTo(140f, 620f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                close()
            }
        }.build()
        return _SettopComponent!!
    }

@Suppress("ObjectPropertyName")
private var _SettopComponent: ImageVector? = null
