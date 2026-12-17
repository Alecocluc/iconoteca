package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShelfPosition: ImageVector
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
                moveTo(180f, 839f)
                quadTo(155.25f, 839f, 137.63f, 821.37f)
                quadTo(120f, 803.75f, 120f, 779f)
                lineTo(120f, 638f)
                lineTo(840f, 638f)
                lineTo(840f, 779f)
                quadTo(840f, 803.75f, 822.38f, 821.37f)
                quadTo(804.75f, 839f, 780f, 839f)
                lineTo(180f, 839f)
                close()
                moveTo(650f, 578f)
                lineTo(650f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 578f)
                lineTo(650f, 578f)
                close()
                moveTo(120f, 578f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(310f, 120f)
                lineTo(310f, 578f)
                lineTo(120f, 578f)
                close()
                moveTo(370f, 578f)
                lineTo(370f, 120f)
                lineTo(590f, 120f)
                lineTo(590f, 578f)
                lineTo(370f, 578f)
                close()
            }
        }.build()
        return _ShelfPosition!!
    }

@Suppress("ObjectPropertyName")
private var _ShelfPosition: ImageVector? = null
