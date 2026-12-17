package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Table: ImageVector
    get() {
        if (_Table != null) {
            return _Table!!
        }
        _Table = ImageVector.Builder(
            name = "Table",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 620f)
                lineTo(120f, 620f)
                lineTo(120f, 840f)
                lineTo(450f, 840f)
                lineTo(450f, 620f)
                close()
                moveTo(510f, 620f)
                lineTo(510f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 620f)
                lineTo(510f, 620f)
                close()
                moveTo(450f, 560f)
                lineTo(450f, 340f)
                lineTo(120f, 340f)
                lineTo(120f, 560f)
                lineTo(450f, 560f)
                close()
                moveTo(510f, 560f)
                lineTo(840f, 560f)
                lineTo(840f, 340f)
                lineTo(510f, 340f)
                lineTo(510f, 560f)
                close()
                moveTo(120f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 120f)
                lineTo(120f, 120f)
                lineTo(120f, 280f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null
