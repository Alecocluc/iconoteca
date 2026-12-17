package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Floor: ImageVector
    get() {
        if (_Floor != null) {
            return _Floor!!
        }
        _Floor = ImageVector.Builder(
            name = "Floor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 870f)
                lineTo(120f, 810f)
                lineTo(270f, 810f)
                lineTo(270f, 630f)
                lineTo(450f, 630f)
                lineTo(450f, 450f)
                lineTo(630f, 450f)
                lineTo(630f, 270f)
                lineTo(810f, 270f)
                lineTo(810f, 120f)
                lineTo(870f, 120f)
                lineTo(870f, 330f)
                lineTo(690f, 330f)
                lineTo(690f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 690f)
                lineTo(330f, 690f)
                lineTo(330f, 870f)
                lineTo(120f, 870f)
                close()
            }
        }.build()
        return _Floor!!
    }

@Suppress("ObjectPropertyName")
private var _Floor: ImageVector? = null
