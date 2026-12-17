package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowForwardIos: ImageVector
    get() {
        if (_ArrowForwardIos != null) {
            return _ArrowForwardIos!!
        }
        _ArrowForwardIos = ImageVector.Builder(
            name = "ArrowForwardIos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304f, 878f)
                lineTo(248f, 821f)
                lineTo(591f, 478f)
                lineTo(248f, 135f)
                lineTo(304f, 78f)
                lineTo(704f, 478f)
                lineTo(304f, 878f)
                close()
            }
        }.build()
        return _ArrowForwardIos!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardIos: ImageVector? = null
