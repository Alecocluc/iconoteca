package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LineWeight: ImageVector
    get() {
        if (_LineWeight != null) {
            return _LineWeight!!
        }
        _LineWeight = ImageVector.Builder(
            name = "LineWeight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 770f)
                lineTo(840f, 770f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(120f, 710f)
                lineTo(120f, 650f)
                lineTo(840f, 650f)
                lineTo(840f, 710f)
                lineTo(120f, 710f)
                close()
                moveTo(120f, 590f)
                lineTo(120f, 500f)
                lineTo(840f, 500f)
                lineTo(840f, 590f)
                lineTo(120f, 590f)
                close()
                moveTo(120f, 440f)
                lineTo(120f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 440f)
                lineTo(120f, 440f)
                close()
            }
        }.build()
        return _LineWeight!!
    }

@Suppress("ObjectPropertyName")
private var _LineWeight: ImageVector? = null
