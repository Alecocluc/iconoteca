package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Edit: ImageVector
    get() {
        if (_Edit != null) {
            return _Edit!!
        }
        _Edit = ImageVector.Builder(
            name = "Edit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(224f, 780f)
                lineTo(696f, 309f)
                lineTo(652f, 265f)
                lineTo(180f, 736f)
                lineTo(180f, 780f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 712f)
                lineTo(737f, 96f)
                lineTo(865f, 224f)
                lineTo(248f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(779f, 223f)
                lineTo(738f, 182f)
                lineTo(779f, 223f)
                close()
                moveTo(674f, 287f)
                lineTo(652f, 265f)
                lineTo(696f, 309f)
                lineTo(674f, 287f)
                close()
            }
        }.build()
        return _Edit!!
    }

@Suppress("ObjectPropertyName")
private var _Edit: ImageVector? = null
