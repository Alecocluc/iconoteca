package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LineStartSquare: ImageVector
    get() {
        if (_LineStartSquare != null) {
            return _LineStartSquare!!
        }
        _LineStartSquare = ImageVector.Builder(
            name = "LineStartSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 640f)
                lineTo(460f, 640f)
                lineTo(460f, 320f)
                lineTo(140f, 320f)
                lineTo(140f, 640f)
                close()
                moveTo(520f, 700f)
                lineTo(80f, 700f)
                lineTo(80f, 260f)
                lineTo(520f, 260f)
                lineTo(520f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 700f)
                close()
                moveTo(300f, 480f)
                close()
            }
        }.build()
        return _LineStartSquare!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartSquare: ImageVector? = null
