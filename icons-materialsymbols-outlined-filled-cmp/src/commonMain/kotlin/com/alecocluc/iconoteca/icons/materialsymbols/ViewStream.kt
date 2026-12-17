package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewStream: ImageVector
    get() {
        if (_ViewStream != null) {
            return _ViewStream!!
        }
        _ViewStream = ImageVector.Builder(
            name = "ViewStream",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 760f)
                lineTo(120f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 760f)
                lineTo(120f, 760f)
                close()
                moveTo(120f, 450f)
                lineTo(120f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 450f)
                lineTo(120f, 450f)
                close()
            }
        }.build()
        return _ViewStream!!
    }

@Suppress("ObjectPropertyName")
private var _ViewStream: ImageVector? = null
