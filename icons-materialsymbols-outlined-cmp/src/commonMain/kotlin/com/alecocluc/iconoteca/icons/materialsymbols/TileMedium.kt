package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TileMedium: ImageVector
    get() {
        if (_TileMedium != null) {
            return _TileMedium!!
        }
        _TileMedium = ImageVector.Builder(
            name = "TileMedium",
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
                lineTo(840f, 200f)
                lineTo(840f, 427f)
                lineTo(120f, 427f)
                close()
                moveTo(180f, 700f)
                lineTo(367f, 700f)
                lineTo(367f, 593f)
                lineTo(180f, 593f)
                lineTo(180f, 700f)
                close()
                moveTo(592f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 593f)
                lineTo(592f, 593f)
                lineTo(592f, 700f)
                close()
                moveTo(274f, 646f)
                close()
                moveTo(686f, 646f)
                close()
            }
        }.build()
        return _TileMedium!!
    }

@Suppress("ObjectPropertyName")
private var _TileMedium: ImageVector? = null
