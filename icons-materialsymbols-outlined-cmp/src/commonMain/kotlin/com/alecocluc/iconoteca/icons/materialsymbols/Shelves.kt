package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Shelves: ImageVector
    get() {
        if (_Shelves != null) {
            return _Shelves!!
        }
        _Shelves = ImageVector.Builder(
            name = "Shelves",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 920f)
                lineTo(120f, 40f)
                lineTo(180f, 40f)
                lineTo(180f, 120f)
                lineTo(780f, 120f)
                lineTo(780f, 40f)
                lineTo(840f, 40f)
                lineTo(840f, 920f)
                lineTo(780f, 920f)
                lineTo(780f, 840f)
                lineTo(180f, 840f)
                lineTo(180f, 920f)
                lineTo(120f, 920f)
                close()
                moveTo(180f, 451f)
                lineTo(290f, 451f)
                lineTo(290f, 291f)
                lineTo(510f, 291f)
                lineTo(510f, 451f)
                lineTo(780f, 451f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 451f)
                close()
                moveTo(180f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 620f)
                lineTo(670f, 620f)
                lineTo(670f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 511f)
                lineTo(180f, 511f)
                lineTo(180f, 780f)
                close()
                moveTo(350f, 451f)
                lineTo(450f, 451f)
                lineTo(450f, 351f)
                lineTo(350f, 351f)
                lineTo(350f, 451f)
                close()
                moveTo(510f, 780f)
                lineTo(610f, 780f)
                lineTo(610f, 680f)
                lineTo(510f, 680f)
                lineTo(510f, 780f)
                close()
                moveTo(350f, 451f)
                lineTo(450f, 451f)
                lineTo(350f, 451f)
                close()
                moveTo(510f, 780f)
                lineTo(610f, 780f)
                lineTo(510f, 780f)
                close()
            }
        }.build()
        return _Shelves!!
    }

@Suppress("ObjectPropertyName")
private var _Shelves: ImageVector? = null
