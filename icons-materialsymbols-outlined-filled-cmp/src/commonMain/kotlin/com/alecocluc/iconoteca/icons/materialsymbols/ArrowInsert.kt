package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowInsert: ImageVector
    get() {
        if (_ArrowInsert != null) {
            return _ArrowInsert!!
        }
        _ArrowInsert = ImageVector.Builder(
            name = "ArrowInsert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(718f, 714f)
                lineTo(306f, 302f)
                lineTo(306f, 680f)
                lineTo(246f, 680f)
                lineTo(246f, 200f)
                lineTo(726f, 200f)
                lineTo(726f, 260f)
                lineTo(348f, 260f)
                lineTo(760f, 672f)
                lineTo(718f, 714f)
                close()
            }
        }.build()
        return _ArrowInsert!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowInsert: ImageVector? = null
