package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AutoAwesomeMosaic: ImageVector
    get() {
        if (_AutoAwesomeMosaic != null) {
            return _AutoAwesomeMosaic!!
        }
        _AutoAwesomeMosaic = ImageVector.Builder(
            name = "AutoAwesomeMosaic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(451f, 120f)
                lineTo(451f, 840f)
                close()
                moveTo(511f, 449f)
                lineTo(511f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 449f)
                lineTo(511f, 449f)
                close()
                moveTo(511f, 840f)
                lineTo(511f, 509f)
                lineTo(840f, 509f)
                lineTo(840f, 840f)
                lineTo(511f, 840f)
                close()
            }
        }.build()
        return _AutoAwesomeMosaic!!
    }

@Suppress("ObjectPropertyName")
private var _AutoAwesomeMosaic: ImageVector? = null
