package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LineStartArrowNotch: ImageVector
    get() {
        if (_LineStartArrowNotch != null) {
            return _LineStartArrowNotch!!
        }
        _LineStartArrowNotch = ImageVector.Builder(
            name = "LineStartArrowNotch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 760f)
                lineTo(80f, 480f)
                lineTo(520f, 200f)
                lineTo(367f, 450f)
                lineTo(870f, 450f)
                lineTo(870f, 510f)
                lineTo(367f, 510f)
                lineTo(520f, 760f)
                close()
            }
        }.build()
        return _LineStartArrowNotch!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartArrowNotch: ImageVector? = null
