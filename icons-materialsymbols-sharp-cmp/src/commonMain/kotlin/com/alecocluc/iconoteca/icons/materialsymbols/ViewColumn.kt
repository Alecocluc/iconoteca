package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewColumn: ImageVector
    get() {
        if (_ViewColumn != null) {
            return _ViewColumn!!
        }
        _ViewColumn = ImageVector.Builder(
            name = "ViewColumn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 760f)
                lineTo(120f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 760f)
                lineTo(120f, 760f)
                close()
                moveTo(180f, 700f)
                lineTo(340f, 700f)
                lineTo(340f, 260f)
                lineTo(180f, 260f)
                lineTo(180f, 700f)
                close()
                moveTo(400f, 700f)
                lineTo(560f, 700f)
                lineTo(560f, 260f)
                lineTo(400f, 260f)
                lineTo(400f, 700f)
                close()
                moveTo(620f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 260f)
                lineTo(620f, 260f)
                lineTo(620f, 700f)
                close()
            }
        }.build()
        return _ViewColumn!!
    }

@Suppress("ObjectPropertyName")
private var _ViewColumn: ImageVector? = null
