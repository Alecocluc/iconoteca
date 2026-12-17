package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SwapHoriz: ImageVector
    get() {
        if (_SwapHoriz != null) {
            return _SwapHoriz!!
        }
        _SwapHoriz = ImageVector.Builder(
            name = "SwapHoriz",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(273f, 800f)
                lineTo(80f, 607f)
                lineTo(273f, 414f)
                lineTo(315f, 456f)
                lineTo(194f, 577f)
                lineTo(510f, 577f)
                lineTo(510f, 637f)
                lineTo(194f, 637f)
                lineTo(315f, 758f)
                lineTo(273f, 800f)
                close()
                moveTo(687f, 546f)
                lineTo(645f, 504f)
                lineTo(766f, 383f)
                lineTo(450f, 383f)
                lineTo(450f, 323f)
                lineTo(766f, 323f)
                lineTo(645f, 202f)
                lineTo(687f, 160f)
                lineTo(880f, 353f)
                lineTo(687f, 546f)
                close()
            }
        }.build()
        return _SwapHoriz!!
    }

@Suppress("ObjectPropertyName")
private var _SwapHoriz: ImageVector? = null
