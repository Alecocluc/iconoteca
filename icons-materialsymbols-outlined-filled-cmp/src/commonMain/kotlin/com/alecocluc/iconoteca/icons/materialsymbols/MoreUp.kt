package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoreUp: ImageVector
    get() {
        if (_MoreUp != null) {
            return _MoreUp!!
        }
        _MoreUp = ImageVector.Builder(
            name = "MoreUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 640f)
                lineTo(700f, 260f)
                lineTo(320f, 260f)
                lineTo(320f, 200f)
                lineTo(760f, 200f)
                lineTo(760f, 640f)
                lineTo(700f, 640f)
                close()
                moveTo(500f, 840f)
                lineTo(500f, 460f)
                lineTo(120f, 460f)
                lineTo(120f, 400f)
                lineTo(560f, 400f)
                lineTo(560f, 840f)
                lineTo(500f, 840f)
                close()
            }
        }.build()
        return _MoreUp!!
    }

@Suppress("ObjectPropertyName")
private var _MoreUp: ImageVector? = null
