package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LineEndSquare: ImageVector
    get() {
        if (_LineEndSquare != null) {
            return _LineEndSquare!!
        }
        _LineEndSquare = ImageVector.Builder(
            name = "LineEndSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 640f)
                lineTo(820f, 640f)
                lineTo(820f, 320f)
                lineTo(500f, 320f)
                lineTo(500f, 640f)
                close()
                moveTo(440f, 700f)
                lineTo(440f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 260f)
                lineTo(880f, 260f)
                lineTo(880f, 700f)
                lineTo(440f, 700f)
                close()
                moveTo(660f, 480f)
                close()
            }
        }.build()
        return _LineEndSquare!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndSquare: ImageVector? = null
