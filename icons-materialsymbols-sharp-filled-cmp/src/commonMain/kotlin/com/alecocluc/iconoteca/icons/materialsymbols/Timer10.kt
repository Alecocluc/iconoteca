package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Timer10: ImageVector
    get() {
        if (_Timer10 != null) {
            return _Timer10!!
        }
        _Timer10 = ImageVector.Builder(
            name = "Timer10",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 680f)
                lineTo(720f, 680f)
                lineTo(720f, 280f)
                lineTo(535f, 280f)
                lineTo(535f, 680f)
                close()
                moveTo(455f, 760f)
                lineTo(455f, 200f)
                lineTo(800f, 200f)
                lineTo(800f, 760f)
                lineTo(455f, 760f)
                close()
                moveTo(255f, 760f)
                lineTo(255f, 280f)
                lineTo(161f, 280f)
                lineTo(161f, 200f)
                lineTo(335f, 200f)
                lineTo(335f, 760f)
                lineTo(255f, 760f)
                close()
            }
        }.build()
        return _Timer10!!
    }

@Suppress("ObjectPropertyName")
private var _Timer10: ImageVector? = null
