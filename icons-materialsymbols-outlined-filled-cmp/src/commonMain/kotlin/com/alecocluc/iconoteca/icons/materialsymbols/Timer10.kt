package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Timer10: ImageVector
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
                moveTo(535f, 760f)
                quadTo(501.67f, 760f, 478.33f, 736.67f)
                quadTo(455f, 713.33f, 455f, 680f)
                lineTo(455f, 280f)
                quadTo(455f, 246.67f, 478.33f, 223.33f)
                quadTo(501.67f, 200f, 535f, 200f)
                lineTo(720f, 200f)
                quadTo(753.33f, 200f, 776.67f, 223.33f)
                quadTo(800f, 246.67f, 800f, 280f)
                lineTo(800f, 680f)
                quadTo(800f, 713.33f, 776.67f, 736.67f)
                quadTo(753.33f, 760f, 720f, 760f)
                lineTo(535f, 760f)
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
