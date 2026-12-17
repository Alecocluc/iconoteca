package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ViewCozy: ImageVector
    get() {
        if (_ViewCozy != null) {
            return _ViewCozy!!
        }
        _ViewCozy = ImageVector.Builder(
            name = "ViewCozy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 420f)
                lineTo(120f, 120f)
                lineTo(420f, 120f)
                lineTo(420f, 420f)
                lineTo(120f, 420f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 540f)
                lineTo(420f, 540f)
                lineTo(420f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(540f, 420f)
                lineTo(540f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 420f)
                lineTo(540f, 420f)
                close()
                moveTo(540f, 840f)
                lineTo(540f, 540f)
                lineTo(840f, 540f)
                lineTo(840f, 840f)
                lineTo(540f, 840f)
                close()
            }
        }.build()
        return _ViewCozy!!
    }

@Suppress("ObjectPropertyName")
private var _ViewCozy: ImageVector? = null
