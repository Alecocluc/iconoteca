package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HorizontalAlignLeft: ImageVector
    get() {
        if (_HorizontalAlignLeft != null) {
            return _HorizontalAlignLeft!!
        }
        _HorizontalAlignLeft = ImageVector.Builder(
            name = "HorizontalAlignLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 160f)
                lineTo(180f, 160f)
                lineTo(180f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(430f, 670f)
                lineTo(240f, 480f)
                lineTo(434f, 286f)
                lineTo(477f, 329f)
                lineTo(356f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(356f, 510f)
                lineTo(473f, 627f)
                lineTo(430f, 670f)
                close()
            }
        }.build()
        return _HorizontalAlignLeft!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalAlignLeft: ImageVector? = null
