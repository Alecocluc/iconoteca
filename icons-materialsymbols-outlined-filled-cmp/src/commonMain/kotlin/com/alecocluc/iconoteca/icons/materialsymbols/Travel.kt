package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Travel: ImageVector
    get() {
        if (_Travel != null) {
            return _Travel!!
        }
        _Travel = ImageVector.Builder(
            name = "Travel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(393f, 841f)
                lineTo(298f, 662f)
                lineTo(118f, 566f)
                lineTo(177f, 507f)
                lineTo(325f, 534f)
                lineTo(447f, 413f)
                lineTo(120f, 274f)
                lineTo(192f, 202f)
                lineTo(588f, 271f)
                lineTo(721f, 138f)
                quadTo(742f, 117f, 771.5f, 117f)
                quadTo(801f, 117f, 822f, 138f)
                quadTo(843f, 159f, 843f, 188.5f)
                quadTo(843f, 218f, 822f, 239f)
                lineTo(689f, 372f)
                lineTo(758f, 768f)
                lineTo(686f, 840f)
                lineTo(547f, 513f)
                lineTo(426f, 635f)
                lineTo(452f, 782f)
                lineTo(393f, 841f)
                close()
            }
        }.build()
        return _Travel!!
    }

@Suppress("ObjectPropertyName")
private var _Travel: ImageVector? = null
