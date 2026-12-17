package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Edit: ImageVector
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
                moveTo(121f, 840f)
                lineTo(121f, 712f)
                lineTo(737f, 96f)
                lineTo(865f, 224f)
                lineTo(249f, 840f)
                lineTo(121f, 840f)
                close()
                moveTo(739f, 263f)
                lineTo(779f, 223f)
                lineTo(738f, 182f)
                lineTo(698f, 222f)
                lineTo(739f, 263f)
                close()
            }
        }.build()
        return _Edit!!
    }

@Suppress("ObjectPropertyName")
private var _Edit: ImageVector? = null
