package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TileSmall: ImageVector
    get() {
        if (_TileSmall != null) {
            return _TileSmall!!
        }
        _TileSmall = ImageVector.Builder(
            name = "TileSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 760f)
                lineTo(120f, 533f)
                lineTo(427f, 533f)
                lineTo(427f, 760f)
                lineTo(120f, 760f)
                close()
                moveTo(532f, 760f)
                lineTo(532f, 533f)
                lineTo(840f, 533f)
                lineTo(840f, 760f)
                lineTo(532f, 760f)
                close()
                moveTo(120f, 427f)
                lineTo(120f, 200f)
                lineTo(427f, 200f)
                lineTo(427f, 427f)
                lineTo(120f, 427f)
                close()
                moveTo(532f, 427f)
                lineTo(532f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 427f)
                lineTo(532f, 427f)
                close()
            }
        }.build()
        return _TileSmall!!
    }

@Suppress("ObjectPropertyName")
private var _TileSmall: ImageVector? = null
