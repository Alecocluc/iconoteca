package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ViewColumn: ImageVector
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
                lineTo(340f, 200f)
                lineTo(340f, 760f)
                lineTo(120f, 760f)
                close()
                moveTo(370f, 760f)
                lineTo(370f, 200f)
                lineTo(590f, 200f)
                lineTo(590f, 760f)
                lineTo(370f, 760f)
                close()
                moveTo(620f, 760f)
                lineTo(620f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 760f)
                lineTo(620f, 760f)
                close()
            }
        }.build()
        return _ViewColumn!!
    }

@Suppress("ObjectPropertyName")
private var _ViewColumn: ImageVector? = null
