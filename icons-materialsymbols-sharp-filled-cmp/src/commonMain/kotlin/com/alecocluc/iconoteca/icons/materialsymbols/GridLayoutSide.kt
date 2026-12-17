package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.GridLayoutSide: ImageVector
    get() {
        if (_GridLayoutSide != null) {
            return _GridLayoutSide!!
        }
        _GridLayoutSide = ImageVector.Builder(
            name = "GridLayoutSide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 840f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(530f, 840f)
                lineTo(530f, 120f)
                lineTo(120f, 120f)
                lineTo(120f, 840f)
                close()
                moveTo(840f, 840f)
                lineTo(840f, 120f)
                lineTo(590f, 120f)
                lineTo(590f, 840f)
                lineTo(840f, 840f)
                close()
            }
        }.build()
        return _GridLayoutSide!!
    }

@Suppress("ObjectPropertyName")
private var _GridLayoutSide: ImageVector? = null
