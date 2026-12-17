package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ShelfPosition: ImageVector
    get() {
        if (_ShelfPosition != null) {
            return _ShelfPosition!!
        }
        _ShelfPosition = ImageVector.Builder(
            name = "ShelfPosition",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 839f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 839f)
                lineTo(120f, 839f)
                close()
                moveTo(180f, 779f)
                lineTo(780f, 779f)
                lineTo(780f, 638f)
                lineTo(180f, 638f)
                lineTo(180f, 779f)
                close()
                moveTo(650f, 578f)
                lineTo(780f, 578f)
                lineTo(780f, 180f)
                lineTo(650f, 180f)
                lineTo(650f, 578f)
                close()
                moveTo(180f, 578f)
                lineTo(310f, 578f)
                lineTo(310f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 578f)
                close()
                moveTo(370f, 578f)
                lineTo(590f, 578f)
                lineTo(590f, 180f)
                lineTo(370f, 180f)
                lineTo(370f, 578f)
                close()
            }
        }.build()
        return _ShelfPosition!!
    }

@Suppress("ObjectPropertyName")
private var _ShelfPosition: ImageVector? = null
