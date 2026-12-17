package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NorthEast: ImageVector
    get() {
        if (_NorthEast != null) {
            return _NorthEast!!
        }
        _NorthEast = ImageVector.Builder(
            name = "NorthEast",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202f, 800f)
                lineTo(160f, 758f)
                lineTo(658f, 260f)
                lineTo(364f, 260f)
                lineTo(364f, 200f)
                lineTo(760f, 200f)
                lineTo(760f, 596f)
                lineTo(700f, 596f)
                lineTo(700f, 302f)
                lineTo(202f, 800f)
                close()
            }
        }.build()
        return _NorthEast!!
    }

@Suppress("ObjectPropertyName")
private var _NorthEast: ImageVector? = null
