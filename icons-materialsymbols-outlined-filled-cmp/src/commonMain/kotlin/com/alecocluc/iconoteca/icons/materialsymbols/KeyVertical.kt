package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyVertical: ImageVector
    get() {
        if (_KeyVertical != null) {
            return _KeyVertical!!
        }
        _KeyVertical = ImageVector.Builder(
            name = "KeyVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(572.5f, 371.5f)
                quadTo(610f, 334f, 610f, 280f)
                quadTo(610f, 226f, 572.5f, 188.5f)
                quadTo(535f, 151f, 481f, 151f)
                quadTo(427f, 151f, 389.5f, 188.5f)
                quadTo(352f, 226f, 352f, 280f)
                quadTo(352f, 334f, 389.5f, 371.5f)
                quadTo(427f, 409f, 481f, 409f)
                quadTo(535f, 409f, 572.5f, 371.5f)
                close()
                moveTo(483f, 920f)
                lineTo(337f, 793f)
                lineTo(421f, 690f)
                lineTo(337f, 606f)
                lineTo(408f, 535f)
                lineTo(408f, 503f)
                quadTo(333f, 484f, 287f, 422.5f)
                quadTo(241f, 361f, 241f, 280f)
                quadTo(241f, 180f, 311f, 110f)
                quadTo(381f, 40f, 481f, 40f)
                quadTo(581f, 40f, 651f, 110f)
                quadTo(721f, 180f, 721f, 280f)
                quadTo(721f, 365f, 674.5f, 422.5f)
                quadTo(628f, 480f, 556f, 503f)
                lineTo(556f, 847f)
                lineTo(483f, 920f)
                close()
            }
        }.build()
        return _KeyVertical!!
    }

@Suppress("ObjectPropertyName")
private var _KeyVertical: ImageVector? = null
