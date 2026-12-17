package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HorizontalAlignRight: ImageVector
    get() {
        if (_HorizontalAlignRight != null) {
            return _HorizontalAlignRight!!
        }
        _HorizontalAlignRight = ImageVector.Builder(
            name = "HorizontalAlignRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 800f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 800f)
                lineTo(780f, 800f)
                close()
                moveTo(526f, 674f)
                lineTo(483f, 631f)
                lineTo(604f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(604f, 450f)
                lineTo(487f, 333f)
                lineTo(530f, 290f)
                lineTo(720f, 480f)
                lineTo(526f, 674f)
                close()
            }
        }.build()
        return _HorizontalAlignRight!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalAlignRight: ImageVector? = null
