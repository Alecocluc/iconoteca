package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Table: ImageVector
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
                lineTo(120f, 780f)
                quadTo(120f, 804.75f, 137.63f, 822.37f)
                quadTo(155.25f, 840f, 180f, 840f)
                lineTo(450f, 840f)
                lineTo(450f, 620f)
                close()
                moveTo(510f, 620f)
                lineTo(510f, 840f)
                lineTo(780f, 840f)
                quadTo(804.75f, 840f, 822.38f, 822.37f)
                quadTo(840f, 804.75f, 840f, 780f)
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
                lineTo(840f, 180f)
                quadTo(840f, 155.25f, 822.38f, 137.62f)
                quadTo(804.75f, 120f, 780f, 120f)
                lineTo(180f, 120f)
                quadTo(155.25f, 120f, 137.63f, 137.62f)
                quadTo(120f, 155.25f, 120f, 180f)
                lineTo(120f, 280f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null
