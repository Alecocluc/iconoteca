package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DoneOutline: ImageVector
    get() {
        if (_DoneOutline != null) {
            return _DoneOutline!!
        }
        _DoneOutline = ImageVector.Builder(
            name = "DoneOutline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(381f, 718f)
                lineTo(834f, 265f)
                lineTo(791f, 222f)
                lineTo(381f, 632f)
                lineTo(170f, 421f)
                lineTo(127f, 464f)
                lineTo(381f, 718f)
                close()
                moveTo(381f, 803f)
                lineTo(42f, 464f)
                lineTo(170f, 336f)
                lineTo(381f, 547f)
                lineTo(791f, 137f)
                lineTo(919f, 265f)
                lineTo(381f, 803f)
                close()
            }
        }.build()
        return _DoneOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DoneOutline: ImageVector? = null
