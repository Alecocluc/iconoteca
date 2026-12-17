package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CardsStar: ImageVector
    get() {
        if (_CardsStar != null) {
            return _CardsStar!!
        }
        _CardsStar = ImageVector.Builder(
            name = "CardsStar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(478f, 511f)
                lineTo(569f, 456f)
                lineTo(660f, 511f)
                lineTo(636f, 407f)
                lineTo(716f, 338f)
                lineTo(611f, 329f)
                lineTo(569f, 231f)
                lineTo(527f, 329f)
                lineTo(422f, 338f)
                lineTo(502f, 407f)
                lineTo(478f, 511f)
                close()
                moveTo(154f, 886f)
                lineTo(74f, 269f)
                lineTo(198f, 255f)
                lineTo(198f, 762f)
                lineTo(806f, 762f)
                lineTo(815f, 807f)
                lineTo(154f, 886f)
                close()
                moveTo(258f, 702f)
                lineTo(258f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 702f)
                lineTo(258f, 702f)
                close()
            }
        }.build()
        return _CardsStar!!
    }

@Suppress("ObjectPropertyName")
private var _CardsStar: ImageVector? = null
