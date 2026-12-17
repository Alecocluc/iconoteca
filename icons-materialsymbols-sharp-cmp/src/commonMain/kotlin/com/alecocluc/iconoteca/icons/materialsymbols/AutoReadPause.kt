package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AutoReadPause: ImageVector
    get() {
        if (_AutoReadPause != null) {
            return _AutoReadPause!!
        }
        _AutoReadPause = ImageVector.Builder(
            name = "AutoReadPause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 560f)
                lineTo(430f, 560f)
                lineTo(430f, 240f)
                lineTo(370f, 240f)
                lineTo(370f, 560f)
                close()
                moveTo(530f, 560f)
                lineTo(590f, 560f)
                lineTo(590f, 240f)
                lineTo(530f, 240f)
                lineTo(530f, 560f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 720f)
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
        return _AutoReadPause!!
    }

@Suppress("ObjectPropertyName")
private var _AutoReadPause: ImageVector? = null
