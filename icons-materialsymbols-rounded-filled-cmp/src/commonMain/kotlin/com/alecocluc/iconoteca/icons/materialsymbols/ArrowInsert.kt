package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowInsert: ImageVector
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
                moveTo(306f, 302f)
                lineTo(306f, 650f)
                quadTo(306f, 662.75f, 297.32f, 671.37f)
                quadTo(288.65f, 680f, 275.82f, 680f)
                quadTo(263f, 680f, 254.5f, 671.37f)
                quadTo(246f, 662.75f, 246f, 650f)
                lineTo(246f, 230f)
                quadTo(246f, 217.25f, 254.63f, 208.62f)
                quadTo(263.25f, 200f, 276f, 200f)
                lineTo(696f, 200f)
                quadTo(708.75f, 200f, 717.38f, 208.68f)
                quadTo(726f, 217.35f, 726f, 230.18f)
                quadTo(726f, 243f, 717.38f, 251.5f)
                quadTo(708.75f, 260f, 696f, 260f)
                lineTo(348f, 260f)
                lineTo(739f, 651f)
                quadTo(748f, 660f, 748f, 672f)
                quadTo(748f, 684f, 739f, 693f)
                quadTo(730f, 702f, 718f, 702f)
                quadTo(706f, 702f, 697f, 693f)
                lineTo(306f, 302f)
                close()
            }
        }.build()
        return _ArrowInsert!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowInsert: ImageVector? = null
