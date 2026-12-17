package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NorthWest: ImageVector
    get() {
        if (_NorthWest != null) {
            return _NorthWest!!
        }
        _NorthWest = ImageVector.Builder(
            name = "NorthWest",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(758f, 800f)
                lineTo(260f, 302f)
                lineTo(260f, 596f)
                lineTo(200f, 596f)
                lineTo(200f, 200f)
                lineTo(596f, 200f)
                lineTo(596f, 260f)
                lineTo(302f, 260f)
                lineTo(800f, 758f)
                lineTo(758f, 800f)
                close()
            }
        }.build()
        return _NorthWest!!
    }

@Suppress("ObjectPropertyName")
private var _NorthWest: ImageVector? = null
