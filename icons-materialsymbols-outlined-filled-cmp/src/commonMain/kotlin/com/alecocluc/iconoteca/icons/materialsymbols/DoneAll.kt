package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DoneAll: ImageVector
    get() {
        if (_DoneAll != null) {
            return _DoneAll!!
        }
        _DoneAll = ImageVector.Builder(
            name = "DoneAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(294f, 718f)
                lineTo(70f, 494f)
                lineTo(113f, 451f)
                lineTo(294f, 632f)
                lineTo(337f, 675f)
                lineTo(294f, 718f)
                close()
                moveTo(464f, 718f)
                lineTo(240f, 494f)
                lineTo(283f, 451f)
                lineTo(464f, 632f)
                lineTo(848f, 248f)
                lineTo(891f, 291f)
                lineTo(464f, 718f)
                close()
                moveTo(464f, 548f)
                lineTo(421f, 505f)
                lineTo(678f, 248f)
                lineTo(721f, 291f)
                lineTo(464f, 548f)
                close()
            }
        }.build()
        return _DoneAll!!
    }

@Suppress("ObjectPropertyName")
private var _DoneAll: ImageVector? = null
