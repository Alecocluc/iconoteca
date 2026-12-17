package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowTopRight: ImageVector
    get() {
        if (_ArrowTopRight != null) {
            return _ArrowTopRight!!
        }
        _ArrowTopRight = ImageVector.Builder(
            name = "ArrowTopRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 800f)
                lineTo(200f, 325f)
                lineTo(685f, 325f)
                lineTo(523f, 163f)
                lineTo(566f, 120f)
                lineTo(800f, 357f)
                lineTo(567f, 590f)
                lineTo(524f, 547f)
                lineTo(686f, 385f)
                lineTo(260f, 385f)
                lineTo(260f, 800f)
                lineTo(200f, 800f)
                close()
            }
        }.build()
        return _ArrowTopRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTopRight: ImageVector? = null
