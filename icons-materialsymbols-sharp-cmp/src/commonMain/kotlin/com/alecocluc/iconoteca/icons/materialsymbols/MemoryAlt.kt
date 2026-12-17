package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MemoryAlt: ImageVector
    get() {
        if (_MemoryAlt != null) {
            return _MemoryAlt!!
        }
        _MemoryAlt = ImageVector.Builder(
            name = "MemoryAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 590f)
                lineTo(310f, 590f)
                lineTo(310f, 370f)
                lineTo(250f, 370f)
                lineTo(250f, 590f)
                close()
                moveTo(450f, 590f)
                lineTo(510f, 590f)
                lineTo(510f, 370f)
                lineTo(450f, 370f)
                lineTo(450f, 590f)
                close()
                moveTo(650f, 590f)
                lineTo(710f, 590f)
                lineTo(710f, 370f)
                lineTo(650f, 370f)
                lineTo(650f, 590f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 260f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
                moveTo(210f, 840f)
                lineTo(210f, 760f)
                lineTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(210f, 200f)
                lineTo(210f, 120f)
                lineTo(270f, 120f)
                lineTo(270f, 200f)
                lineTo(450f, 200f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 200f)
                lineTo(690f, 200f)
                lineTo(690f, 120f)
                lineTo(750f, 120f)
                lineTo(750f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 760f)
                lineTo(750f, 760f)
                lineTo(750f, 840f)
                lineTo(690f, 840f)
                lineTo(690f, 760f)
                lineTo(510f, 760f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                lineTo(450f, 760f)
                lineTo(270f, 760f)
                lineTo(270f, 840f)
                lineTo(210f, 840f)
                close()
            }
        }.build()
        return _MemoryAlt!!
    }

@Suppress("ObjectPropertyName")
private var _MemoryAlt: ImageVector? = null
