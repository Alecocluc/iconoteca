package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TransitEnterexit: ImageVector
    get() {
        if (_TransitEnterexit != null) {
            return _TransitEnterexit!!
        }
        _TransitEnterexit = ImageVector.Builder(
            name = "TransitEnterexit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 720f)
                lineTo(240f, 319f)
                lineTo(335f, 319f)
                lineTo(335f, 551f)
                lineTo(647f, 239f)
                lineTo(721f, 313f)
                lineTo(409f, 625f)
                lineTo(641f, 625f)
                lineTo(641f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _TransitEnterexit!!
    }

@Suppress("ObjectPropertyName")
private var _TransitEnterexit: ImageVector? = null
