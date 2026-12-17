package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BorderAll: ImageVector
    get() {
        if (_BorderAll != null) {
            return _BorderAll!!
        }
        _BorderAll = ImageVector.Builder(
            name = "BorderAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 840f)
                lineTo(510f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(510f, 450f)
                lineTo(510f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 450f)
                lineTo(510f, 450f)
                close()
                moveTo(120f, 450f)
                lineTo(120f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 450f)
                lineTo(120f, 450f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _BorderAll!!
    }

@Suppress("ObjectPropertyName")
private var _BorderAll: ImageVector? = null
