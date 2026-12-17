package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HorizontalSplit: ImageVector
    get() {
        if (_HorizontalSplit != null) {
            return _HorizontalSplit!!
        }
        _HorizontalSplit = ImageVector.Builder(
            name = "HorizontalSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 760f)
                lineTo(120f, 440f)
                lineTo(840f, 440f)
                lineTo(840f, 760f)
                lineTo(120f, 760f)
                close()
                moveTo(120f, 380f)
                lineTo(120f, 320f)
                lineTo(840f, 320f)
                lineTo(840f, 380f)
                lineTo(120f, 380f)
                close()
                moveTo(120f, 260f)
                lineTo(120f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 260f)
                lineTo(120f, 260f)
                close()
            }
        }.build()
        return _HorizontalSplit!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalSplit: ImageVector? = null
