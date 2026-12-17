package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MoveItem: ImageVector
    get() {
        if (_MoveItem != null) {
            return _MoveItem!!
        }
        _MoveItem = ImageVector.Builder(
            name = "MoveItem",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(824f, 510f)
                lineTo(323f, 510f)
                lineTo(323f, 450f)
                lineTo(824f, 450f)
                lineTo(735f, 361f)
                lineTo(778f, 318f)
                lineTo(940f, 480f)
                lineTo(778f, 642f)
                lineTo(735f, 599f)
                lineTo(824f, 510f)
                close()
                moveTo(580f, 390f)
                lineTo(580f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(580f, 780f)
                lineTo(580f, 570f)
                lineTo(640f, 570f)
                lineTo(640f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(640f, 120f)
                lineTo(640f, 390f)
                lineTo(580f, 390f)
                close()
            }
        }.build()
        return _MoveItem!!
    }

@Suppress("ObjectPropertyName")
private var _MoveItem: ImageVector? = null
